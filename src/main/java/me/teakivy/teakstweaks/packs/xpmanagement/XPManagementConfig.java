package me.teakivy.teakstweaks.packs.xpmanagement;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/xp-management")
public record XPManagementConfig(
        @ConfigOption("8")
        @Range(min = 1)
        @Comment("How much XP is taken when bottling XP")
        int takeXpAmount,

        @ConfigOption("7")
        @Range(min = 0)
        @Comment("How much xp is given when throwing the XP bottle")
        int returnXpAmount,

        @ConfigOption("true")
        @Comment("Whether or not to display how much XP a bottle has in its item Lore")
        boolean displayAmount,

        @ConfigOption("true")
        @Comment("Whether or not to allow players to smelt the bottle for 100% xp back")
        boolean allowSmelting,

        @ConfigOption("true")
        @Comment("Whether or not players can sneak to use all bottles in their hand")
        boolean sneakToBottleAll
) {}
