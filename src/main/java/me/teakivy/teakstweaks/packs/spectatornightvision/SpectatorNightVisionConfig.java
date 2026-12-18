package me.teakivy.teakstweaks.packs.spectatornightvision;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/spectator-night-vision")
public record SpectatorNightVisionConfig(
        @ConfigOption("true")
        @Comment("Whether or not to auto-enable night vision when in spectator")
        boolean autoEnable
) {}
