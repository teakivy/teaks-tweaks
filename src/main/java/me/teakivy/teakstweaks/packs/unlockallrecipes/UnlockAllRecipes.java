package me.teakivy.teakstweaks.packs.unlockallrecipes;

import me.teakivy.teakstweaks.TeaksTweaks;
import me.teakivy.teakstweaks.packs.BasePack;
import me.teakivy.teakstweaks.utils.permission.Permission;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.Keyed;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.Recipe;

import java.util.ArrayList;
import java.util.Iterator;

public class UnlockAllRecipes extends BasePack {
    ArrayList<NamespacedKey> recipes = new ArrayList<>();

    public UnlockAllRecipes() {
        super(TTPack.UNLOCK_ALL_RECIPES, Material.KNOWLEDGE_BOOK);

    }

    public void grantAll(Player player) {
        if (!Permission.UNLOCK_ALL_RECIPES.check(player)) return;
        Iterator<Recipe> it = TeaksTweaks.getInstance().getServer().recipeIterator();
        while (it.hasNext()) {
            if (it.next() instanceof Keyed keyed) {
                NamespacedKey key = keyed.getKey();
                if (!key.getNamespace().equals("bukkit") && !player.hasDiscoveredRecipe(key)) player.discoverRecipe(key);
            }
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        grantAll(event.getPlayer());
    }
}
