package me.teakivy.teakstweaks.packs.thundershrine;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/thunder-shrine")
public record ThunderShrineConfig(
        @ConfigOption("true")
        @Comment("Whether or not to show particles where shrines are")
        boolean idleParticles,

        @Comment("Settings for summoning")
        SummoningSettings summoning
) {
    public record SummoningSettings(
        @ConfigOption("NETHER_STAR")
        @Comment("What material is needed to summon a storm. Changing this may cause issues if you don't know what you are doing.")
        String summoningItem,

        @ConfigOption("true")
        @Comment("Whether or not to strike lightning when summoning a storm")
        boolean strikeLightning,

        @ConfigOption("true")
        @Comment("Whether or not to show particles when summoning a storm")
        boolean showParticles,

        @ConfigOption("true")
        @Comment("Whether or not to broadcast a message when a storm begins")
        boolean broadcastMessage
    ) {}
}
