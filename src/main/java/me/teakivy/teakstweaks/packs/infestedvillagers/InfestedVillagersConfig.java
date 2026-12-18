package me.teakivy.teakstweaks.packs.infestedvillagers;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/infested-villagers")
@Validate(InfestationTimeValidator.class)
public record InfestedVillagersConfig(
        @ConfigOption("120")
        @Range(min = 0, max = Long.MAX_VALUE / 20L - 1)
        @Comment("Minimum time (in seconds) for a villager to transform")
        long minTime,

        @ConfigOption("300")
        @Range(min = 0, max = Long.MAX_VALUE / 20L - 1)
        @Comment("Maximum time (in seconds) for a villager to transform")
        long maxTime
) {}
