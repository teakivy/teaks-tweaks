package me.teakivy.teakstweaks.utils.register;

import me.teakivy.teakstweaks.utils.config.gen.ConfigurationLoader;
import me.teakivy.teakstweaks.utils.config.gen.MainConfig;
import me.teakivy.teakstweaks.utils.recipe.RecipeManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import me.teakivy.teakstweaks.TeaksTweaks;
import me.teakivy.teakstweaks.packs.quickcommands.QuickCommands;
import java.util.ArrayList;
import java.util.List;

public class Register {

    public static void registerAll() {
        RecipeManager.beginBatch();

        try {
            registerCraftingTweaks();
            registerPacks();
        } finally {
            RecipeManager.flushBatch();
        }

        registerCommands();
        QuickCommands.registerCommands();
        refreshClients();
    }

    public static void registerPacks() {
        RuntimeException failures = null;
        for (TTPack pack : TTPack.values()) {
            try { pack.instantiate(); pack.register(); }
            catch (RuntimeException e) {
                if (failures == null) failures = new IllegalStateException("Pack initialization failed");
                failures.addSuppressed(e);
                TeaksTweaks.getInstance().getLogger().log(java.util.logging.Level.SEVERE, "Failed to initialize " + pack, e);
            }
        }
        if (failures != null) throw failures;
    }

    public static List<TTPack> getEnabledPacks() {
        List<TTPack> enabled = new ArrayList<>();
        for (TTPack pack : TTPack.values()) {
            if (pack.isRegistered()) {
                enabled.add(pack);
            }
        }
        return enabled;
    }

    public static void registerCraftingTweaks() {
        for (TTCraftingTweak craftingTweak : TTCraftingTweak.values()) {
            craftingTweak.register();
        }
    }

    public static List<TTCraftingTweak> getEnabledCraftingTweaks() {
        List<TTCraftingTweak> enabled = new ArrayList<>();
        for (TTCraftingTweak craftingTweak : TTCraftingTweak.values()) {
            if (craftingTweak.isRegistered()) {
                enabled.add(craftingTweak);
            }
        }
        return enabled;
    }

    public static void registerCommands() {
        for (TTCommand command : TTCommand.values()) {
            command.register();
        }
    }

    public static List<TTCommand> getEnabledCommands() {
        List<TTCommand> enabled = new ArrayList<>();
        for (TTCommand command : TTCommand.values()) {
            if (command.isEnabled()) {
                enabled.add(command);
            }
        }
        return enabled;
    }

    public static void reloadCraftingTweaks() {
        for (TTCraftingTweak tweak : TTCraftingTweak.values()) {
            if (tweak.isRegistered() && !tweak.isEnabled()) {
                tweak.unregister();
            }
        }

        for (TTCraftingTweak tweak : TTCraftingTweak.values()) {
            if (!tweak.isRegistered() && tweak.isEnabled()) {
                tweak.register();
            }
        }

    }

    public static void unregisterPacks() {
        TTPack[] packs = TTPack.values();
        RuntimeException failures = null;
        for (int i = packs.length - 1; i >= 0; i--) {
            try { packs[i].unregister(); }
            catch (RuntimeException e) {
                if (failures == null) failures = new IllegalStateException("Pack cleanup failed");
                failures.addSuppressed(e);
                TeaksTweaks.getInstance().getLogger().log(java.util.logging.Level.SEVERE, "Failed to unregister " + packs[i], e);
            }
        }
        if (failures != null) throw failures;
    }

    public static void unregisterAll() {
        RecipeManager.beginBatch();

        try {
            try {
                unregisterPacks();
            } finally {
                for (TTCraftingTweak tweak : TTCraftingTweak.values()) {
                    tweak.unregister();
                }
            }
        } finally {
            RecipeManager.flushBatch();
        }
    }

    public static void reloadAll() {
        if (!Bukkit.isPrimaryThread()) {
            throw new IllegalStateException(
                    "Reload must run on the server thread");
        }

        // Preflight every file before unregistering anything. Invalid edits leave the
        // current packs, commands and config handles untouched.
        ConfigurationLoader.Prepared prepared = ConfigurationLoader.prepare();
        prepared.save();

        String oldLanguage = MainConfig.settings().serverLanguage();

        RecipeManager.beginBatch();

        try {
            unregisterPacks();

            prepared.apply();
            TeaksTweaks.getTranslationManager().loadTranslations();
            TeaksTweaks.getInstance().reloadUpdateChecker();

            if (!java.util.Objects.equals(
                    oldLanguage,
                    MainConfig.settings().serverLanguage())) {

                for (TTCraftingTweak tweak : TTCraftingTweak.values()) {
                    tweak.unregister();
                }
            }

            me.teakivy.teakstweaks.utils.miniblock.MiniBlockUtils.invalidate();

            reloadCraftingTweaks();
            registerPacks();
        } finally {
            RecipeManager.flushBatch();
        }

        refreshClients();
    }

    public static void refreshClients() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (player.getOpenInventory().title().equals(net.kyori.adventure.text.Component.translatable("mechanics.gui.title"))) player.closeInventory();
            if (TTPack.UNLOCK_ALL_RECIPES.isRegistered())
                ((me.teakivy.teakstweaks.packs.unlockallrecipes.UnlockAllRecipes) TTPack.UNLOCK_ALL_RECIPES.getPack()).grantAll(player);
            player.updateCommands();
        }
    }
}
