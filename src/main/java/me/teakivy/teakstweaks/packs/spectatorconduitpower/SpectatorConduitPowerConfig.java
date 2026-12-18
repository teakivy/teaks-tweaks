package me.teakivy.teakstweaks.packs.spectatorconduitpower;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/spectator-conduit-power")
public record SpectatorConduitPowerConfig(
        @ConfigOption("true")
        @Comment("Whether or not to auto-enable conduit power when in spectator")
        boolean autoEnable
) {}
