package me.teakivy.teakstweaks.packs.miniblocks;

import me.teakivy.teakstweaks.packs.ConfigurablePack;
import me.teakivy.teakstweaks.utils.miniblock.MiniBlockUtils;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.Material;
import org.bukkit.inventory.StonecuttingRecipe;

public class MiniBlocks extends ConfigurablePack<MiniBlocksConfig> {

    public MiniBlocks() {
        super(TTPack.MINI_BLOCKS, Material.STONECUTTER);
    }

    @Override
    protected void onEnable() {
        for (StonecuttingRecipe recipe : MiniBlockUtils.getAllStonecuttingRecipes()) {
            addRecipe(recipe);
        }
    }
}
