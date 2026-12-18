package me.teakivy.teakstweaks.packs.spawn;

import me.teakivy.teakstweaks.packs.ConfigurablePack;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.Material;

public class Spawn extends ConfigurablePack<SpawnConfig> {

        public Spawn() {
            super(TTPack.SPAWN, Material.COMPASS);
        }
}
