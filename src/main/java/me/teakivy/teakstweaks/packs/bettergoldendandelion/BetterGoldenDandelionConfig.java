package me.teakivy.teakstweaks.packs.bettergoldendandelion;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/better-golden-dandelion")
public record BetterGoldenDandelionConfig(
        @ConfigOption("true")
        @Comment("Whether or not to allow shrinking adult mobs back into baby mobs")
        boolean allowShrinking,

        @ConfigOption("true")
        @Comment("Whether or not to allow growing baby mobs into adult mobs")
        boolean allowGrowing
) {}
