package me.teakivy.teakstweaks.utils.config;

import org.bukkit.configuration.ConfigurationSection;

import java.lang.reflect.Constructor;

public final class ConfigDeserializer {

    private ConfigDeserializer() {}

    public static <T> T deserialize(
            Class<T> type,
            ConfigurationSection section
    ) {
        ConfigSchema schema = ConfigSchema.of(type);

        Object[] values = new Object[schema.fields().size()];
        Class<?>[] types = new Class<?>[values.length];

        for (int i = 0; i < values.length; i++) {
            ConfigField field = schema.fields().get(i);

            types[i] = field.type();
            values[i] = readField(field, section);
        }

        try {
            Constructor<T> constructor =
                    type.getDeclaredConstructor(types);

            T instance = constructor.newInstance(values);

            ConfigValidation.validateRecord(schema, instance);

            return instance;

        } catch (ReflectiveOperationException e) {
            throw new IllegalArgumentException(
                    "Failed to construct " + type.getSimpleName(), e
            );
        }
    }

    private static Object readField(
            ConfigField field,
            ConfigurationSection section
    ) {
        String key = field.key();
        Object value;

        if (field.isSection()) {
            ConfigurationSection nested =
                    section.getConfigurationSection(key);

            if (nested == null) {
                throw new IllegalArgumentException(
                        "Missing configuration section: " + key
                );
            }

            value = deserialize(field.type(), nested);

        } else {
            value = section.get(key);

            if (value == null) {
                throw new IllegalArgumentException(
                        "Missing configuration value: " + key
                );
            }

            value = ConfigTypeConverter.convert(field, value);
        }

        ConfigValidation.validateField(field, value);

        return value;
    }
}