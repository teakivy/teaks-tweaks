package me.teakivy.teakstweaks.packs.leadanything;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/lead-anything")
public record LeadAnythingConfig(
        @ConfigOption("false")
        @Comment("Allow bosses (elder guardians, ender dragons, wardens, withers) to be leashed")
        boolean allowBosses,

        @ConfigOption("true")
        @Comment("Allow non-leashable aquatic mobs (fish, tadpoles, turtles) to be leashed")
        boolean allowAquatic,

        @ConfigOption("true")
        @Comment("Allow hostile mobs to be leashed")
        boolean allowHostile,

        @ConfigOption("true")
        @Comment("Allow non-leashable passive mobs (bats, pandas) to be leashed")
        boolean allowPassive,

        @ConfigOption("true")
        @Comment("Allow villagers & wandering traders to be leashed")
        boolean allowVillagers
) {}
