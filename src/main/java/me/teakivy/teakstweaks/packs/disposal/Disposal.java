package me.teakivy.teakstweaks.packs.disposal;

import me.teakivy.teakstweaks.packs.ConfigurablePack;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.Material;

public class Disposal  extends ConfigurablePack<DisposalConfig> {

    public Disposal() {
        super(TTPack.DISPOSAL, Material.LAVA_BUCKET);
    }
}
