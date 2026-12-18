package me.teakivy.teakstweaks.packs.homes;

import me.teakivy.teakstweaks.utils.config.annotations.*;
import me.teakivy.teakstweaks.utils.config.TeleportCooldownConfig;

@Config("packs/homes")
public record HomesConfig(
        @ConfigOption("0")
        @Range(min = 0)
        @Comment("Enter how many homes a player can have. Use 0 for unlimited homes.")
        int maxHomes,

        @ConfigOption("0")
        @Range(min = 0)
        @Comment("Enter the number of seconds required to wait between uses of the home command")
        int teleportCooldown
) implements TeleportCooldownConfig {}
