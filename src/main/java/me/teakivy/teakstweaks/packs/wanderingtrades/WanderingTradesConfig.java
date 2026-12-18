package me.teakivy.teakstweaks.packs.wanderingtrades;

import me.teakivy.teakstweaks.utils.config.annotations.*;
import java.util.List;

@Config("packs/wandering-trades")
public record WanderingTradesConfig(
        @Comment("Mini Blocks section of Wandering Trades")
        MiniBlocksSettings miniBlocks,

        @Comment("Player heads section of Wandering Trades")
        PlayerHeadsSettings playerHeads
) {
    public record MiniBlocksSettings(
        @ConfigOption("true")
        @Comment("Whether or not Wandering Trader's have mini blocks")
        boolean hasMiniBlocks,

        @ConfigOption("4")
        @Range(min = 0)
        @Comment("How many mini block trades a trader will have")
        int amountOfTrades,

        @ConfigOption("8")
        @Range(min = 1)
        @Comment("How many of each mini block a trader will sell")
        int perTrade
    ) {}

    public record PlayerHeadsSettings(
        @ConfigOption("false")
        @Comment("Whether or not Wandering Trader's have player heads")
        boolean hasPlayerHeads,

        @ConfigOption("3")
        @Range(min = 0)
        @Comment("How many player head trades a trader will have")
        int amountOfTrades,

        @ConfigOption("3")
        @Range(min = 1)
        @Comment("How many of each player head a trader will sell")
        int perTrade,

        @ConfigOption("false")
        @Comment("Read the server whitelist instead of the player name list")
        boolean readFromWhitelist,

        @ConfigOption(
                "[\"BdoubleO100\", \"Cubfan135\", \"Docm77\", \"EthosLab\", " +
                "\"FalseSymmetry\", \"GeminiTay\", \"GoodTimesWithScar\", \"Grian\", " +
                "\"Hypnotizd\", \"iJevin\", \"impulseSV\", \"JoeHills\", " +
                "\"Keralis\", \"MumboJumbo\", \"PearlescentMoon\", \"Rendog\", " +
                "\"Skizzleman\", \"SmallishBeans\", \"TangoTek\", \"VintageBeef\", " +
                "\"Welsknight\", \"xBCrafted\", \"Xisumavoid\", \"Zedaph\", " +
                "\"ZombieCleo\"]"
        )
        @Comment({
            "What Players will be available in the Wandering Trader shop. (Default: Hermitcraft members)",
            "To add your own set of heads, just make a list using ` - ` and put the in game name of the players you want."
        })
        List<String> players
    ) {}
}
