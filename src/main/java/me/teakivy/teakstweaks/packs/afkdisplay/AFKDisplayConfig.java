package me.teakivy.teakstweaks.packs.afkdisplay;

import me.teakivy.teakstweaks.utils.config.annotations.Comment;
import me.teakivy.teakstweaks.utils.config.annotations.Config;
import me.teakivy.teakstweaks.utils.config.annotations.ConfigOption;
import me.teakivy.teakstweaks.utils.config.annotations.Range;

@Config("packs/afk-display")
public record AFKDisplayConfig(

        @ConfigOption("true")
        @Comment("Whether to display the AFK badge before an AFK player's name.")
        boolean displayBadge,

        @ConfigOption("<gray>[AFK]</gray>")
        @Comment("The badge to show when AFK.")
        String badge,

        @ConfigOption("gray")
        @Comment({
                "The color to change the player's name to when they are AFK.",
                "Use 'none' to leave the player's name color unchanged."
        })
        String nameColor,

        @ConfigOption("5")
        @Comment("How long a player needs to be still before getting AFK (in minutes).")
        @Range(min = 1)
        int afkAfter,

        @ConfigOption("-1")
        @Comment({
                "How long a player can be AFK before being kicked (in minutes).",
                "Use -1 to disable kicking.",
                "Use 0 to kick immediately."
        })
        @Range(min = -1)
        int kickAfter,

        @ConfigOption("You have been kicked for AFK!")
        @Comment("Message to show when AFK kicked.")
        String kickMessage,

        @ConfigOption("true")
        @Comment("Whether users can use the /afk command to mark themselves as AFK.")
        boolean allowAFKCommand,

        @Comment("Message settings:")
        MessageSettings message

) {

    public record MessageSettings(
        @ConfigOption("true")
        @Comment("Whether the AFK message should be displayed to the AFK player.")
        boolean displayToSelf,

        @ConfigOption("false")
        @Comment("Whether the AFK message should be displayed to everyone other than the AFK player.")
        boolean displayToEveryone,

        @ConfigOption("true")
        @Comment("Whether the AFK message should be displayed to the server console.")
        boolean displayToConsole
    ) {}
}
