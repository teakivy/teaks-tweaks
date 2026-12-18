package me.teakivy.teakstweaks.packs.harderendprogression;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/harder-end-progression")
public record HarderEndProgressionConfig(
        @ConfigOption("1")
        @Range(min = 0, max = 3)
        @Comment({
            "Items needed to craft an Eye of Ender",
            "Level 0",
            "  - Blaze Powder",
            "  - Ender Pearl (Vanilla Recipe)",
            "Level 1 -",
            "  - Blaze Powder",
            "  - Ender Pearl",
            "  - Wind Charge",
            "Level 2",
            "  - Phantom Membrane",
            "  - Blaze Powder",
            "  - Ender Pearl",
            "  - Wind Charge",
            "  - Amethyst Shard",
            "Level 3",
            "  - Prismarine Shard",
            "  - Phantom Membrane",
            "  - Blaze Powder",
            "  - Wind Charge",
            "  - Amethyst Shard",
            "  - Ghast Tear",
            "  - Resin Clump",
            "  - Echo Shard"
        })
        int difficultyLevel,

        @ConfigOption("20")
        @Range(min = 0, max = 100)
        @Comment({
            "Change the Eye will break when used from 0-100.",
            "    0   - Will never break",
            "    100 - will break every time"
        })
        int breakChance
) {}
