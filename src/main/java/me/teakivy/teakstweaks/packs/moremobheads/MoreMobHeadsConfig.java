package me.teakivy.teakstweaks.packs.moremobheads;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/more-mob-heads")
public record MoreMobHeadsConfig(
        @ConfigOption("false")
        @Comment("Allow creepers, skeletons, and zombies to drop their heads & skulls")
        boolean useBaseHeads
) {}
