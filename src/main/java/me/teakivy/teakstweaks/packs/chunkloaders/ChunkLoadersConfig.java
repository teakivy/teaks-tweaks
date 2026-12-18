package me.teakivy.teakstweaks.packs.chunkloaders;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/chunk-loaders")
public record ChunkLoadersConfig(
        @ConfigOption("true")
        @Comment("Whether or not the chunk loader will show particles")
        boolean showParticles,

        @ConfigOption("NETHER_STAR")
        @Comment("The item it takes to load a chunk")
        String cost
) {}
