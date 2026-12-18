package me.teakivy.teakstweaks.packs.cauldronconcrete;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/cauldron-concrete")
public record CauldronConcreteConfig(
        @ConfigOption("true")
        @Comment("Whether or not hardening takes a water level from the cauldron")
        boolean dropsWaterLevel
) {}
