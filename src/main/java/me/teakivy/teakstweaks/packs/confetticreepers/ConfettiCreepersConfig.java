package me.teakivy.teakstweaks.packs.confetticreepers;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/confetti-creepers")
public record ConfettiCreepersConfig(
        @ConfigOption("100")
        @Range(min = 0, max = 100)
        @Comment("The % Chance a creeper will be a confetti creeper")
        int confettiChance,

        @ConfigOption("50")
        @Range(min = 0, max = 100)
        @Comment("The % of damage to reduce from explosion damage on entities (players, mobs, etc)")
        int entityDamageReduction,

        @ConfigOption("false")
        @Comment("Whether or not to do damage to blocks nearby")
        boolean doBlockDamage
) {}
