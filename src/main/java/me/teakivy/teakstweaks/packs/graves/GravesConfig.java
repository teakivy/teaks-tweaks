package me.teakivy.teakstweaks.packs.graves;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/graves")
public record GravesConfig(
        @ConfigOption("true")
        @Comment("Whether or not graves hold the players xp")
        boolean holdXp,

        @ConfigOption("false")
        @Comment("Whether or not to hold all xp or just the xp dropped on death")
        boolean keepAllXp,

        @ConfigOption("true")
        @Comment("Whether or not it sends a message to the player telling the location of their grave")
        boolean locatable,

        @ConfigOption("false")
        @Comment("Whether or not all players can take from a players grave")
        boolean allowRobbing,

        @ConfigOption("true")
        @Comment("Whether or not to allow graves to be placed above the void")
        boolean allowVoidGraves,

        @ConfigOption("true")
        @Comment("Whether or not to allow graves to be generated when a player's inventory is empty")
        boolean allowEmptyGraves,

        @ConfigOption("true")
        @Comment("Whether or not to generate a grave when a player dies in creative mode")
        boolean creativeGraves,

        @ConfigOption("true")
        @Comment({
            "Whether or not creative players will drop their items on death",
            "If allow-empty-graves is false, and this is false, creative players will not generate graves"
        })
        boolean creativeDrops,

        @ConfigOption("true")
        @Comment("Whether or not to allow graves to generate when a player dies in lava")
        boolean generateInLava,

        @ConfigOption("false")
        @Comment({
            "Whether or not an info blob is sent to the console when a grave is created",
            "Includes the grave location, the player who died, and the items in the grave"
        })
        boolean consoleInfo,

        @ConfigOption("0")
        @Range(min = 0)
        @Comment({
            "The minimum xp level a player must reach before a grave can be generated",
            "If set to 0, graves will always generate",
            "Example: If level-threshold is 5, and a player dies with 4 levels, the player will drop their items normally",
            "If level-threshold is 5, and a player dies with 5+ levels, the player will generate a grave"
        })
        int levelThreshold,

        @ConfigOption("true")
        @Comment("Whether or not to allow graves to be placed in water, if false, graves will generate on the surface of the water (or the next clear space above the water)")
        boolean allowWaterGraves,

        @ConfigOption("true")
        @Comment("Whether or not to split the armored elytra item when a grave generates")
        boolean splitArmoredElytra
) {}
