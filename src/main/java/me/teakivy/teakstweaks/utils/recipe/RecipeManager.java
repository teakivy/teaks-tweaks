package me.teakivy.teakstweaks.utils.recipe;

import me.teakivy.teakstweaks.TeaksTweaks;
import org.bukkit.Bukkit;
import org.bukkit.Keyed;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.Recipe;

import java.util.*;

public class RecipeManager implements Listener {
    private static final List<RecipeData> recipes = new ArrayList<>();
    private static final Map<String, Map<NamespacedKey, Recipe>> removedRecipes = new HashMap<>();

    private static final Map<NamespacedKey, Recipe> pendingAdditions = new LinkedHashMap<>();
    private static final Set<NamespacedKey> pendingRemovals = new LinkedHashSet<>();

    private static boolean batching = false;

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        for (RecipeData recipe : recipes) {
            recipe.grantRecipe(event.getPlayer());
        }
    }

    public static void beginBatch() {
        if (batching) {
            throw new IllegalStateException("Recipe batch already active");
        }

        batching = true;
    }

    public static void flushBatch() {
        if (!batching) return;

        try {
            if (!pendingRemovals.isEmpty()) {
                Bukkit.removeRecipes(pendingRemovals);

                for (NamespacedKey key : pendingRemovals) {
                    if (Bukkit.getRecipe(key) != null) {
                        throw new IllegalStateException(
                                "Recipe removal failed: " + key);
                    }
                }
            }

            if (!pendingAdditions.isEmpty()) {
                Bukkit.addRecipes(pendingAdditions.values());

                for (NamespacedKey key : pendingAdditions.keySet()) {
                    if (Bukkit.getRecipe(key) == null) {
                        throw new IllegalStateException(
                                "Recipe registration failed: " + key);
                    }
                }
            }

            for (RecipeData recipe : recipes) {
                if (pendingAdditions.containsKey(recipe.getKey())) {
                    recipe.grantRecipe();
                }
            }
        } finally {
            pendingAdditions.clear();
            pendingRemovals.clear();
            batching = false;
        }
    }

    public static boolean isBatching() {
        return batching;
    }

    public static Recipe getRecipe(NamespacedKey key) {
        if (pendingAdditions.containsKey(key)) {
            return pendingAdditions.get(key);
        }

        if (pendingRemovals.contains(key)) {
            return null;
        }

        return Bukkit.getRecipe(key);
    }

    private static boolean addRecipe(Recipe recipe) {
        NamespacedKey key = ((Keyed) recipe).getKey();

        if (getRecipe(key) != null) return false;

        if (batching) {
            pendingAdditions.put(key, recipe);
            return true;
        }

        return Bukkit.addRecipe(recipe);
    }

    private static boolean removeRecipe(NamespacedKey key) {
        if (getRecipe(key) == null) return false;

        if (batching) {
            pendingAdditions.remove(key);

            if (Bukkit.getRecipe(key) != null) {
                pendingRemovals.add(key);
            }

            return true;
        }

        return Bukkit.removeRecipe(key);
    }

    public static void register(RecipeData recipe) {
        if (!addRecipe(recipe.getRecipe())) {
            throw new IllegalStateException(
                    "Recipe registration failed: " + recipe.getKey());
        }

        recipes.add(recipe);

        if (!batching) {
            recipe.grantRecipe();
        }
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
        if (!recipes.contains(recipe)) return;

        recipe.revokeRecipe();

        if (!removeRecipe(recipe.getKey())) {
            throw new IllegalStateException(
                    "Recipe removal failed: " + recipe.getKey());
        }

        recipes.remove(recipe);
    }

    public static void unregister(List<RecipeData> recipes) {
        for (RecipeData recipe : new ArrayList<>(recipes)) {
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

        for (String parent : new ArrayList<>(removedRecipes.keySet())) {
            restore(parent);
        }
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
        Recipe original = getRecipe(key);

        if (original == null) return;

        if (removeRecipe(key)) {
            removedRecipes
                    .computeIfAbsent(parent, k -> new HashMap<>())
                    .putIfAbsent(key, original);
        }
    }

    public static void restore(String parent) {
        Map<NamespacedKey, Recipe> originals = removedRecipes.get(parent);

        if (originals == null) return;

        originals.entrySet().removeIf(entry ->
                getRecipe(entry.getKey()) == null
                        && addRecipe(entry.getValue()));

        if (originals.isEmpty()) {
            removedRecipes.remove(parent);
        } else {
            TeaksTweaks.getInstance().getLogger().warning(
                    "Could not restore all recipes for "
                            + parent + ": " + originals.keySet());
        }
    }
}