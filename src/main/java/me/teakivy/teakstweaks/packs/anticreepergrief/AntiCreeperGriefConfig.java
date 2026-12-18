package me.teakivy.teakstweaks.packs.anticreepergrief;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/anti-creeper-grief")
public record AntiCreeperGriefConfig(
        @ConfigOption("false")
        boolean doBlockDamage,

        @ConfigOption("false")
        boolean doEntityDamage
) {}
