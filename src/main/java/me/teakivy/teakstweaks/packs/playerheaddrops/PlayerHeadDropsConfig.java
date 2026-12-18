package me.teakivy.teakstweaks.packs.playerheaddrops;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/player-head-drops")
public record PlayerHeadDropsConfig(
        @ConfigOption("true")
        @Comment("Whether to display who killed the player in the items lore (default: true)")
        boolean displayKiller
) {}
