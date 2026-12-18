package me.teakivy.teakstweaks.packs.backtobed;

import me.teakivy.teakstweaks.packs.ConfigurablePack;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.Material;

public class BackToBed extends ConfigurablePack<BackToBedConfig> {

    public BackToBed() {
        super(TTPack.BACK_TO_BED, Material.RED_BED);
    }
}
