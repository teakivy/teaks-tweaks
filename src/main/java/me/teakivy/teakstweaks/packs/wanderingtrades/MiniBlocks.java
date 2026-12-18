package me.teakivy.teakstweaks.packs.wanderingtrades;

import me.teakivy.teakstweaks.utils.config.gen.MainConfig;
import me.teakivy.teakstweaks.packs.ConfigurablePack;
import me.teakivy.teakstweaks.utils.miniblock.MiniBlockUtils;
import org.bukkit.inventory.MerchantRecipe;
import java.util.*;

public class MiniBlocks {

    public static List<MerchantRecipe> getBlockTrades() {
        List<MerchantRecipe> recipes = new ArrayList<>();
        int amount = ConfigurablePack.config(WanderingTradesConfig.class).miniBlocks().amountOfTrades();
        List<Integer> numbers = new ArrayList<>();

        if (!ConfigurablePack.config(WanderingTradesConfig.class).miniBlocks().hasMiniBlocks()) return recipes;

        if (MainConfig.internal().devMode()) {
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
