package me.teakivy.teakstweaks.packs.easieraxolotlbreeding;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/easier-axolotl-breeding")
public record EasierAxolotlBreedingConfig(
        @ConfigOption("true")
        @Comment("Whether or not to allow the vanilla method with buckets of tropical fish")
        boolean allowBuckets
) {}
