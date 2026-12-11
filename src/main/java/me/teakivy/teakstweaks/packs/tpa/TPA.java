package me.teakivy.teakstweaks.packs.tpa;

import me.teakivy.teakstweaks.packs.BasePack;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.Material;

public class TPA extends BasePack {

    public TPA() {
        super(TTPack.TPA, Material.BEACON);
    }
    @Override
    protected void onDisable() {
        TPAHandler.clearRequests();
    }
}
