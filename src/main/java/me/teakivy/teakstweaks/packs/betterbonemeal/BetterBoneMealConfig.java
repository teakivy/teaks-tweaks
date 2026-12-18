package me.teakivy.teakstweaks.packs.betterbonemeal;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/better-bone-meal")
public record BetterBoneMealConfig(
        @ConfigOption("true")
        @Comment("Using bone meal on small flowers will spread them to nearby grass blocks")
        boolean allowSmallFlowers,

        @ConfigOption("true")
        @Comment("Using bone meal on sugar cane will grow it to its maximum height")
        boolean allowSugarCane,

        @ConfigOption("true")
        @Comment("Using bone meal on cactus will grow it one block (up to its maximum height) or generate a cactus flower")
        boolean allowCactus,

        @ConfigOption("true")
        @Comment("Using bone meal on leaf litter generate one new leaf litter on the block, or drop a new leaf litter item")
        boolean allowLeafLitter,

        @ConfigOption("true")
        @Comment("Using bone meal on a torch flower will spread it to nearby grass blocks")
        boolean allowTorchflowers,

        @ConfigOption("true")
        @Comment("Using bone meal on a pitcher plant will drop a new pitcher plant item")
        boolean allowPitcherPlant
) {}
