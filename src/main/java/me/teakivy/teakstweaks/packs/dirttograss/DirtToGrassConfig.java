package me.teakivy.teakstweaks.packs.dirttograss;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/dirt-to-grass")
public record DirtToGrassConfig(
        @ConfigOption("0.3")
        @Range(min = 0, max = 1)
        @Comment("Chance to convert dirt to grass based on the seed type")
        double wheatSeedsChance,

        @ConfigOption("0.03")
        @Range(min = 0, max = 1)
        double melonSeedsChance,

        @ConfigOption("0.03")
        @Range(min = 0, max = 1)
        double pumpkinSeedsChance,

        @ConfigOption("0.03")
        @Range(min = 0, max = 1)
        double beetrootSeedsChance
) {}
