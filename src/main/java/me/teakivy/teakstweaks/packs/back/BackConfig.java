package me.teakivy.teakstweaks.packs.back;

import me.teakivy.teakstweaks.utils.config.annotations.*;
import me.teakivy.teakstweaks.utils.config.TeleportCooldownConfig;

@Config("packs/back")
public record BackConfig(
        @ConfigOption("0")
        @Range(min = 0)
        @Comment("Enter the number of seconds required to wait between uses of the back command")
        int teleportCooldown,

        @ConfigOption("0")
        @Range(min = 0)
        @Comment("Enter the number of seconds required to wait before teleporting")
        int teleportDelay
) implements TeleportCooldownConfig {}
