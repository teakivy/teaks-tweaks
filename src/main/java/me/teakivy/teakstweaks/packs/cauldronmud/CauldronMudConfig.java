package me.teakivy.teakstweaks.packs.cauldronmud;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/cauldron-mud")
public record CauldronMudConfig(
        @ConfigOption("true")
        @Comment("Whether or not converting the mud takes a water level from the cauldron")
        boolean dropsWaterLevel
) {}
