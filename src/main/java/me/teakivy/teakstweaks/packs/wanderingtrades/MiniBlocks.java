package me.teakivy.teakstweaks.packs.wanderingtrades;

import me.teakivy.teakstweaks.utils.config.LegacyConfig;
import me.teakivy.teakstweaks.utils.miniblock.MiniBlockUtils;
import org.bukkit.inventory.MerchantRecipe;

import java.util.*;

public class MiniBlocks {

    public static List<MerchantRecipe> getBlockTrades() {
        List<MerchantRecipe> recipes = new ArrayList<>();
        int amount = LegacyConfig.getInt("packs.wandering-trades.mini-blocks.amount-of-trades");
        List<Integer> numbers = new ArrayList<>();

        if (!LegacyConfig.getBoolean("packs.wandering-trades.mini-blocks.has-mini-blocks")) return recipes;

        if (LegacyConfig.isDevMode()) {
            recipes.addAll(MiniBlockUtils.getAllMerchantRecipes());

            return recipes;
        }

        for (int i = 0; i < amount; i++) {
            List<MerchantRecipe> miniBlocks = MiniBlockUtils.getAllMerchantRecipes();
            Random rand = new Random();
            int num = rand.nextInt(miniBlocks.size());
            if (!numbers.contains(num)) {
                recipes.add(miniBlocks.get(num));
                numbers.add(num);
            } else {
                int num2 = rand.nextInt(miniBlocks.size());
                if (!numbers.contains(num2)) {
                    recipes.add(miniBlocks.get(num));
                    numbers.add(num);
                }
            }
        }

        return recipes;
    }
}
