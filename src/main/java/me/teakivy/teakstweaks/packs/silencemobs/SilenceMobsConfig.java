package me.teakivy.teakstweaks.packs.silencemobs;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/silence-mobs")
public record SilenceMobsConfig(
        @ConfigOption("false")
        @Comment("Whether or not you can silence minecart types")
        boolean allowMinecarts
) {}
