package me.teakivy.teakstweaks.packs.collectibleblocks;

import me.teakivy.teakstweaks.utils.config.annotations.*;
import java.util.List;

@Config("packs/collectible-blocks")
public record CollectibleBlocksConfig(
        @Comment("Makes specified blocks always drop when broken, regardless of the tool used.")
        AlwaysDropSettings alwaysDrop,

        @Comment("Makes specified blocks drop only when broken with a tool that has the Silk Touch enchantment.")
        SilkTouchDropSettings silkTouchDrop
) {
    public record AlwaysDropSettings(
        @ConfigOption("false")
        boolean enabled,

        @ConfigOption(
                "[\"ender_chest\", \"glass\", \"tinted_glass\", \"white_stained_glass\", " +
                "\"light_gray_stained_glass\", \"gray_stained_glass\", \"black_stained_glass\", \"brown_stained_glass\", " +
                "\"red_stained_glass\", \"orange_stained_glass\", \"yellow_stained_glass\", \"lime_stained_glass\", " +
                "\"green_stained_glass\", \"cyan_stained_glass\", \"light_blue_stained_glass\", \"blue_stained_glass\", " +
                "\"purple_stained_glass\", \"magenta_stained_glass\", \"pink_stained_glass\", \"glass_pane\", " +
                "\"white_stained_glass_pane\", \"light_gray_stained_glass_pane\", \"gray_stained_glass_pane\", \"black_stained_glass_pane\", " +
                "\"brown_stained_glass_pane\", \"red_stained_glass_pane\", \"orange_stained_glass_pane\", \"yellow_stained_glass_pane\", " +
                "\"lime_stained_glass_pane\", \"green_stained_glass_pane\", \"cyan_stained_glass_pane\", \"light_blue_stained_glass_pane\", " +
                "\"blue_stained_glass_pane\", \"purple_stained_glass_pane\", \"magenta_stained_glass_pane\", \"pink_stained_glass_pane\"]"
        )
        List<String> blocks
    ) {}

    public record SilkTouchDropSettings(
        @ConfigOption("false")
        boolean enabled,

        @ConfigOption("[\"budding_amethyst\"]")
        List<String> blocks
    ) {}
}
