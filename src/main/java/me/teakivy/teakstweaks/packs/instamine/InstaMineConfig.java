package me.teakivy.teakstweaks.packs.instamine;

import me.teakivy.teakstweaks.utils.config.annotations.*;
import java.util.List;

@Config("packs/insta-mine")
public record InstaMineConfig(
        @ConfigOption(
                "[\"deepslate\", \"deepslate_bricks\", \"cracked_deepslate_bricks\", \"deepslate_tiles\", " +
                "\"cracked_deepslate_tiles\", \"polished_deepslate\", \"chiseled_deepslate\"]"
        )
        List<String> blocks
) {}
