package me.teakivy.teakstweaks.packs.backtobed;

import me.teakivy.teakstweaks.utils.config.annotations.*;
import me.teakivy.teakstweaks.utils.config.TeleportCooldownConfig;

@Config("packs/back-to-bed")
public record BackToBedConfig(
        @ConfigOption("true")
        @Comment("Whether or not the player will be teleported to the world spawn if they have no spawn point.")
        boolean toSpawn,

        @ConfigOption("world")
        @Comment("Name of the world to teleport to the spawn of (ex: 'world', 'world_nether', 'world_the_end', etc)")
        String world,

        @ConfigOption("0")
        @Range(min = 0)
        @Comment("Enter the number of seconds required to wait between uses of the bed command")
        int teleportCooldown,

        @ConfigOption("0")
        @Range(min = 0)
        @Comment("Enter the number of seconds required to wait before teleporting")
        int teleportDelay
) implements TeleportCooldownConfig {}
