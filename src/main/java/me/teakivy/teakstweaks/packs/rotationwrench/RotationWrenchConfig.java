package me.teakivy.teakstweaks.packs.rotationwrench;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/rotation-wrench")
public record RotationWrenchConfig(
        @ConfigOption("true")
        @Comment("Whether or not to rotate redstone components")
        boolean rotateRedstone,

        @ConfigOption("true")
        @Comment("Whether or not to rotate glazed terracotta")
        boolean rotateTerracotta,

        @ConfigOption("false")
        @Comment("Whether or not to suggest the Rotation Wrench Resource pack (shows the wrench as a wrench item instead of carrot on a stick)")
        boolean suggestPack
) {}
