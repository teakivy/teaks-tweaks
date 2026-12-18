package me.teakivy.teakstweaks.utils.config.gen;

import me.teakivy.teakstweaks.utils.config.annotations.*;

public record PluginSettings(

        @ConfigOption("true")
        @Comment("Alert when a new plugin version is available.")
        boolean alertOnNewVersion,

        @ConfigOption("false")
        @Comment("Disable the plugin update checker.")
        boolean disableUpdateChecker,

        @ConfigOption("true")
        @Comment("Enable the /mechanics command.")
        boolean mechanicsCommand,

        @ConfigOption("true")
        @Comment("Include the server log in diagnostic pastes.")
        boolean sendLogInPaste,

        @ConfigOption("en_US")
        @Comment("The default server language.")
        String serverLanguage

) {}