package me.teakivy.teakstweaks.packs.elevators;

import me.teakivy.teakstweaks.utils.config.annotations.*;
import java.util.List;

@Config("packs/elevators")
public record ElevatorsConfig(
        @ConfigOption("ENDER_PEARL")
        @Comment("What Item/Block needs to be dropped to create an elevator")
        String activator,

        @ConfigOption("true")
        @Comment("Whether or not elevators can only teleport between elevators of the same type/block")
        boolean requireSameType,

        @ConfigOption("true")
        @Comment("Whether or not to play the teleport sound upon using the elevator")
        boolean playSound,

        @ConfigOption(
                "[\"WHITE_WOOL\", \"ORANGE_WOOL\", \"MAGENTA_WOOL\", \"LIGHT_BLUE_WOOL\", " +
                "\"YELLOW_WOOL\", \"LIME_WOOL\", \"PINK_WOOL\", \"GRAY_WOOL\", " +
                "\"LIGHT_GRAY_WOOL\", \"CYAN_WOOL\", \"PURPLE_WOOL\", \"BLUE_WOOL\", " +
                "\"BROWN_WOOL\", \"GREEN_WOOL\", \"RED_WOOL\", \"BLACK_WOOL\"]"
        )
        @Comment("What blocks can be used to create an elevator")
        List<String> elevatorBlocks
) {}
