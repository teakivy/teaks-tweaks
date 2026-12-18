package me.teakivy.teakstweaks.packs.spectatoralts;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/spectator-alts")
public record SpectatorAltsConfig(
        @ConfigOption("spectator")
        @Comment({
            "Which gamemode to put alts in when they join",
            "Options: spectator, creative, survival, adventure"
        })
        String gamemode,

        @ConfigOption("true")
        @Comment("Whether or not to force alts to stay in spectator mode")
        boolean forceGamemode,

        @ConfigOption("1")
        @Range(min = -1)
        @Comment({
            "Maximum amount of alts a player can have",
            "OP players have no limit",
            "Set to 0 to only allow OP players to set alts",
            "Set to -1 to allow all players to set unlimited alts",
            "OP players can add alts to other players by using /alts add <alt> <player>"
        })
        int maxAlts,

        @ConfigOption("true")
        @Comment({
            "Whether or not to allow alts to teleport to other players",
            "Alts will always be able to teleport to their main account"
        })
        boolean allowPlayerTeleport
) {}
