package me.teakivy.teakstweaks.packs.fastleafdecay;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/fast-leaf-decay")
public record FastLeafDecayConfig(
        @ConfigOption("5")
        @Range(min = 0)
        @Comment("How long it takes for a tree to start decaying")
        long breakDelay,

        @ConfigOption("2")
        @Range(min = 0)
        @Comment("How long it takes between decays")
        long decayDelay,

        @ConfigOption("true")
        @Comment("Whether or not to decay leaves one by one, or all at once")
        boolean oneByOne,

        @ConfigOption("true")
        @Comment("Whether or not to spawn breaking particles")
        boolean spawnParticles,

        @ConfigOption("true")
        @Comment("Whether or not to play breaking sounds")
        boolean playSounds
) {}
