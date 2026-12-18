package me.teakivy.teakstweaks.packs.disposal;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/disposal")
public record DisposalConfig(
        @ConfigOption("1")
        @Range(min = 1, max = 6)
        @Comment({
            "Amount of rows in the disposal screen",
            "Must be between [1, 6]"
        })
        int size
) {}
