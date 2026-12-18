package me.teakivy.teakstweaks.utils.config;

import me.teakivy.teakstweaks.utils.config.annotations.*;
import me.teakivy.teakstweaks.utils.config.validation.ConfigValidator;
import java.lang.reflect.RecordComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.HashSet;
import java.util.Set;

public record ConfigSchema(
        Class<?> type,
        String file,
        List<String> comments,
        List<ConfigField> fields,
        Class<? extends ConfigValidator<?>> validator
) {

    private static final ClassValue<ConfigSchema> CACHE = new ClassValue<>() {
        @Override
        protected ConfigSchema computeValue(Class<?> type) {
            return parse(type);
        }
    };

    public static ConfigSchema of(Class<?> type) {
        return CACHE.get(type);
    }

    private static ConfigSchema parse(Class<?> type) {
        if (!type.isRecord()) {
            throw new IllegalArgumentException(
                    type.getName() + " is not a record!"
            );
        }

        var config = type.getAnnotation(
                Config.class
        );
        Comment comment = type.getAnnotation(Comment.class);
        Validate validate = type.getAnnotation(Validate.class);

        List<ConfigField> fields = new ArrayList<>();

        Set<String> keys = new HashSet<>();
        for (RecordComponent component : type.getRecordComponents()) {
            ConfigField field = parseField(component);
            if (!keys.add(field.key())) {
                throw new IllegalArgumentException("Duplicate configuration key: " + field.key());
            }
            fields.add(field);
        }

        return new ConfigSchema(
                type,
                config != null ? config.value() + ".yml" : null,
                comment != null ? List.of(comment.value()) : List.of(),
                List.copyOf(fields),
                validate != null ? validate.value() : null
        );
    }

    private static ConfigField parseField(RecordComponent component) {
        ConfigOption option = component.getAnnotation(ConfigOption.class);
        Comment comment = component.getAnnotation(Comment.class);
        Range range = component.getAnnotation(Range.class);
        Validate validate = component.getAnnotation(Validate.class);

        boolean internal = component.isAnnotationPresent(Internal.class);

        String key = toKebabCase(component.getName());

        if (option != null && !option.key().isEmpty()) {
            key = option.key();
        }

        return new ConfigField(
                component,
                key,
                option != null ? option.value() : null,
                comment != null ? List.of(comment.value()) : List.of(),
                range != null ? range.min() : Double.NEGATIVE_INFINITY,
                range != null ? range.max() : Double.POSITIVE_INFINITY,
                validate != null ? validate.value() : null,
                internal
        );
    }

    private static String toKebabCase(String name) {
        return name
                .replaceAll("([A-Z]+)([A-Z][a-z])", "$1-$2")
                .replaceAll("([a-z0-9])([A-Z])", "$1-$2")
                .toLowerCase(Locale.ROOT);
    }
}