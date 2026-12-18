package me.teakivy.teakstweaks.utils.config;

import me.teakivy.teakstweaks.utils.config.validation.ConfigValidator;

import java.lang.reflect.RecordComponent;
import java.util.List;

public record ConfigField(
        RecordComponent component,
        String key,
        String defaultValue,
        List<String> comments,
        double min,
        double max,
        Class<? extends ConfigValidator<?>> validator,
        boolean internal
) {
    public Class<?> type() {
        return component.getType();
    }

    public boolean isSection() {
        return type().isRecord();
    }
}