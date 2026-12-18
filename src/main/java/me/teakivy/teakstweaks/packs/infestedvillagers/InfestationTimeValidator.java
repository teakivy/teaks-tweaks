package me.teakivy.teakstweaks.packs.infestedvillagers;

import me.teakivy.teakstweaks.utils.config.validation.ConfigValidator;

public final class InfestationTimeValidator implements ConfigValidator<InfestedVillagersConfig> {
    @Override
    public void validate(InfestedVillagersConfig value) {
        if (value.minTime() > value.maxTime()) {
            throw new IllegalArgumentException("min-time must not exceed max-time");
        }
        if (value.maxTime() > (Long.MAX_VALUE - 1) / 20) {
            throw new IllegalArgumentException("max-time is too large");
        }
    }
}
