package me.teakivy.teakstweaks.packs.quickcommands;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/quick-commands")
public record QuickCommandsConfig(
        @ConfigOption("true")
        @Comment({
            "Game mode switcher commands"
        })
        boolean gamemode,

        @ConfigOption("true")
        @Comment({
            "Reply commands (/r, /reply)",
            "This overrides minecraft's default message system"
        })
        boolean reply,

        @ConfigOption("true")
        @Comment({
            "Feed command",
            "Sets the player's food level and saturation to full"
        })
        boolean feed,

        @ConfigOption("true")
        @Comment({
            "Heal command",
            "Sets the player's health to full"
        })
        boolean heal,

        @ConfigOption("true")
        @Comment({
            "Fly command",
            "Toggles the player's ability to fly"
        })
        boolean fly,

        @ConfigOption("true")
        @Comment({
            "Ender Chest command",
            "Opens the player's enderchest"
        })
        boolean enderchest,

        @ConfigOption("true")
        @Comment({
            "Crafting Table command",
            "Opens the crafting table"
        })
        boolean craftingtable,

        @ConfigOption("true")
        @Comment({
            "Anvil command",
            "Opens an anvil, still requires appropriate XP"
        })
        boolean anvil,

        @ConfigOption("true")
        @Comment({
            "Cartography Table command",
            "Opens the Cartography Table"
        })
        boolean cartographytable,

        @ConfigOption("true")
        @Comment({
            "Grindstone command",
            "Opens a Grindstone"
        })
        boolean grindstone,

        @ConfigOption("true")
        @Comment({
            "Loom command",
            "Opens a Loom"
        })
        boolean loom,

        @ConfigOption("true")
        @Comment({
            "Smithing Table command",
            "Opens a Smithing Table"
        })
        boolean smithingtable,

        @ConfigOption("true")
        @Comment({
            "Stonecutter command",
            "Opens a Stonecutter"
        })
        boolean stonecutter
) {
    public boolean isEnabled(String commandName) {
        return switch (commandName) {
            case "gms", "gmc", "gma", "gmsp", "gamemode" -> gamemode;
            case "reply" -> reply;
            case "feed" -> feed;
            case "heal" -> heal;
            case "fly" -> fly;
            case "enderchest" -> enderchest;
            case "craftingtable" -> craftingtable;
            case "anvil" -> anvil;
            case "cartographytable" -> cartographytable;
            case "grindstone" -> grindstone;
            case "loom" -> loom;
            case "smithingtable" -> smithingtable;
            case "stonecutter" -> stonecutter;
            default -> false;
        };
    }
}
