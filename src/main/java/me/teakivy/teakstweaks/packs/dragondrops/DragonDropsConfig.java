package me.teakivy.teakstweaks.packs.dragondrops;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/dragon-drops")
public record DragonDropsConfig(
        @Comment("Elytra drop settings.")
        ElytraSettings elytra,

        @Comment("Dragon Egg drop settings.")
        DragonEggSettings dragonEgg
) {
    public record ElytraSettings(
        @ConfigOption("true")
        @Comment("Whether or not the dragon can drop an Elytra")
        boolean drop,

        @ConfigOption("100")
        @Range(min = 0, max = 100)
        @Comment("The chance (0-100) that the dragon will drop an Elytra")
        int chance
    ) {}

    public record DragonEggSettings(
        @ConfigOption("true")
        @Comment("Whether or not the dragon can drop a Dragon Egg")
        boolean drop,

        @ConfigOption("100")
        @Range(min = 0, max = 100)
        @Comment("The chance (0-100) that the dragon will drop a Dragon Egg")
        int chance
    ) {}
}
