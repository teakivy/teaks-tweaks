package me.teakivy.teakstweaks.packs.armoredelytra;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/armored-elytra")
public record ArmoredElytraConfig(
        @ConfigOption("false")
        @Comment("Whether or not to use the chestplate's durability instead of the elytra's durability when merging them")
        boolean useChestplateDurability
) {}
