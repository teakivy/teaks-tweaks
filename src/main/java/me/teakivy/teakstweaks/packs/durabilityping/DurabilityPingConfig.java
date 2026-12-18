package me.teakivy.teakstweaks.packs.durabilityping;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/durability-ping")
public record DurabilityPingConfig(
        @ConfigOption("10")
        @Range(min = 0, max = 100)
        @Comment("What percent to start pinging the player")
        int pingAtPercent,

        @ConfigOption("45")
        @Range(min = 0)
        @Comment("How many seconds to wait between pings")
        int pingCooldown,

        @Comment("Default settings for everyone (customizable per-player)")
        DefaultSettings defaultSettings
) {
    public record DefaultSettings(
        @ConfigOption("true")
        @Comment("Ping for items held in your inventory")
        boolean pingForHandItems,

        @ConfigOption("true")
        @Comment("Ping for armor items")
        boolean pingForArmorItems,

        @ConfigOption("true")
        @Comment("Whether or not to play a sound when pinging")
        boolean pingWithSound,

        @ConfigOption("subtitle")
        @Comment("Where to display durability pings (default: subtitle) [hidden, subtitle, title, chat, actionbar]")
        String display
    ) {}
}
