package me.teakivy.teakstweaks.packs.coordshud;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/coords-hud")
public record CoordsHudConfig(
        @ConfigOption("false")
        @Comment("Whether or not Coordinates Hud will be automatically enabled on join")
        boolean autoEnable,

        @ConfigOption("false")
        @Comment("Whether or not to force users to use Coords HUD")
        boolean forceEnable,

        @ConfigOption("world")
        @Comment("What world (folder name) to get the world time from, if none exists it will take the first loaded world")
        String timeWorld,

        @ConfigOption("false")
        @Comment({
            "Whether or not to use player position instead of block position",
            "This may have unwanted effects on negative values."
        })
        boolean usePlayerPosition,

        @ConfigOption("<gold>XYZ: <white><x> <y> <z>  <gold><direction>      <world_time>")
        @Comment({
            "The format of the coords hud message.",
            "Available variables:",
            "<x> - The X coordinate",
            "<y> - The Y coordinate",
            "<z> - The Z coordinate",
            "<direction> - The direction the player is facing (N, E, S, W)",
            "<world_time> - The current world time in 24hr format (HH:mm)"
        })
        String hudMessage
) {}
