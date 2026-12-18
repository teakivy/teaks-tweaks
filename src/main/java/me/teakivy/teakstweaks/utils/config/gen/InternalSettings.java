package me.teakivy.teakstweaks.utils.config.gen;

import me.teakivy.teakstweaks.utils.config.annotations.*;

public record InternalSettings(

        @Internal
        String createdVersion,

        @Internal
        String version,

        @Internal
        @ConfigOption("false")
        boolean devMode

) {}