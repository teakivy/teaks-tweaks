package me.teakivy.teakstweaks.packs.miniblocks;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/mini-blocks")
public record MiniBlocksConfig(
        @ConfigOption("8")
        @Range(min = 1)
        @Comment("Amount of mini blocks to craft per normal block")
        int perCut
) {}
