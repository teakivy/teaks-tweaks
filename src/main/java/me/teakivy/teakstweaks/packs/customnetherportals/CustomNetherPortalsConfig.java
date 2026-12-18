package me.teakivy.teakstweaks.packs.customnetherportals;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/custom-nether-portals")
public record CustomNetherPortalsConfig(
        @ConfigOption("true")
        @Comment("Whether or not to allow crying obsidian to be used in portal making")
        boolean allowCryingObsidian,

        @ConfigOption("6")
        @Range(min = 1)
        @Comment("How big a portal has to be to be created (Default: 6 - 2x3)")
        int minimumPortalSize,

        @ConfigOption("23")
        @Range(min = 1)
        @Comment({
            "How wide a portal can be (Default: 23)",
            "WARNING: Creating Larger portals may cause messy breaking patterns due to the base Minecraft Game's Limitations"
        })
        int maxPortalWidth,

        @ConfigOption("23")
        @Range(min = 1)
        @Comment({
            "How tall a portal can be (Default: 23)",
            "WARNING: Creating Larger portals may cause messy breaking patterns due to the base Minecraft Game's Limitations"
        })
        int maxPortalHeight
) {}
