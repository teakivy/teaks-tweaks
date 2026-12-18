package me.teakivy.teakstweaks.packs.wanderingtraderannouncements;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/wandering-trader-announcements")
public record WanderingTraderAnnouncementsConfig(
        @ConfigOption("64")
        @Range(min = -1)
        @Comment({
            "How close a player has to be to the Wandering Trader to see the announcement",
            "Set to -1 to announce to all players"
        })
        int radius
) {}
