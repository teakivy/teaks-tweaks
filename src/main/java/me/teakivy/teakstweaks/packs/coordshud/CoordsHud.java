package me.teakivy.teakstweaks.packs.coordshud;

import me.teakivy.teakstweaks.TeaksTweaks;
import me.teakivy.teakstweaks.packs.BasePack;
import me.teakivy.teakstweaks.utils.Key;
import me.teakivy.teakstweaks.utils.config.Config;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class CoordsHud extends BasePack {

    public CoordsHud() {
        super(TTPack.COORDS_HUD, Material.OBSERVER);
    }

    @Override
    protected void onEnable() {
        CoordsHudDisplay.init();
        runTaskTimer(() -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (isEnabled(player)) CoordsHudDisplay.showHud(player);
            }
        }, 1L, 1L);
    }

    @Override
    protected void onDisable() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (isEnabled(player)) player.sendActionBar(net.kyori.adventure.text.Component.empty());
        }
    }

    public static boolean isEnabled(Player player) {
        if (Config.getBoolean("packs.coords-hud.force-enable")) return true;
        PersistentDataContainer data = player.getPersistentDataContainer();

        if (data.has(Key.get("ch_enabled"), PersistentDataType.BOOLEAN)) {
            return data.get(Key.get("ch_enabled"), PersistentDataType.BOOLEAN);
        }

        setEnabled(player, Config.getBoolean("packs.coords-hud.auto-enable") ||
                Config.getBoolean("packs.coords-hud.force-enable"));
        return isEnabled(player);
    }

    public static void setEnabled(Player player, boolean enabled) {
        if (Config.getBoolean("packs.coords-hud.force-enable")) enabled = true;
        PersistentDataContainer data = player.getPersistentDataContainer();

        data.set(Key.get("ch_enabled"), PersistentDataType.BOOLEAN, enabled);
    }
}
