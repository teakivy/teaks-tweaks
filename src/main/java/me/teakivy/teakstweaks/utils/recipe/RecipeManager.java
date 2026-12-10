package me.teakivy.teakstweaks.utils.recipe;

import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.Recipe;

import javax.xml.stream.events.Namespace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecipeManager implements Listener {
    private static final List<RecipeData> recipes = new ArrayList<>();
    private static final Map<String, Map<NamespacedKey, Recipe>> removedRecipes = new HashMap<>();

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        for (RecipeData recipe : recipes) {
            recipe.grantRecipe(event.getPlayer());
        }
    }

    public static void register(RecipeData recipe) {
        recipes.add(recipe);
        recipe.register();
    }

    public static void register(List<RecipeData> recipes) {
        for (RecipeData recipe : recipes) {
            register(recipe);
        }
    }

    public static void register(String parent, Recipe recipe) {
        register(new RecipeData(parent, recipe));
    }

    public static void register(String parent, List<Recipe> recipes) {
        List<RecipeData> recipeData = new ArrayList<>();
        for (Recipe recipe : recipes) {
            recipeData.add(new RecipeData(parent, recipe));
        }
        register(recipeData);
    }

    public static void unregister(RecipeData recipe) {
        recipes.remove(recipe);
        recipe.unregister();
    }

    public static void unregister(List<RecipeData> recipes) {
        for (RecipeData recipe : recipes) {
            unregister(recipe);
        }
    }

    public static void unregister(String parent) {
        List<RecipeData> toRemove = getRecipes(parent);
        unregister(toRemove);
        restore(parent);
    }

    public static void unregisterAll() {
        unregister(new ArrayList<>(recipes));
    }

    public static List<RecipeData> getRecipes() {
        return recipes;
    }

    public static List<RecipeData> getRecipes(String parent) {
        List<RecipeData> parentRecipes = new ArrayList<>();
        for (RecipeData recipe : recipes) {
            if (!recipe.getParent().equals(parent)) continue;
            parentRecipes.add(recipe);
        }
        return parentRecipes;
    }

    public static void remove(String parent, NamespacedKey key) {
        Recipe original = Bukkit.getRecipe(key);

        if (original == null) return;

        if (Bukkit.removeRecipe(key, true)) {
            removedRecipes
                    .computeIfAbsent(parent, k -> new HashMap<>())
                    .putIfAbsent(key, original);
        }
    }

    public static void restore(String parent) {
        Map<NamespacedKey, Recipe> originals =
                removedRecipes.get(parent);

        if (originals == null) return;

        originals.entrySet().removeIf(entry ->
                Bukkit.getRecipe(entry.getKey()) == null
                        && Bukkit.addRecipe(entry.getValue(), true));

        if (originals.isEmpty()) {
            removedRecipes.remove(parent);
        }
    }
}
