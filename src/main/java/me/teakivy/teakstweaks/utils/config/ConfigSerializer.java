package me.teakivy.teakstweaks.utils.config;

import org.bukkit.configuration.ConfigurationSection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

public final class ConfigSerializer {

    private ConfigSerializer() {}

    public static void writeDefaults(
            ConfigSchema schema,
            ConfigurationSection section
    ) {
        boolean first = true;
        for (ConfigField field : schema.fields()) {
            String key = field.key();

            if (field.isSection()) {
                ConfigurationSection nested =
                        section.getConfigurationSection(key);

                if (nested == null) {
                    if (section.isSet(key)) {
                        throw new IllegalArgumentException(
                                "Expected a section at " + key
                        );
                    }

                    nested = section.createSection(key);
                }

                writeDefaults(ConfigSchema.of(field.type()), nested);

            } else if (!section.isSet(key)) {
                Object value = ConfigTypeConverter.parseDefault(field);
                section.set(key, ConfigTypeConverter.toYamlValue(value));
            }

            List<String> comments = new ArrayList<>();

            if (!first) {
                comments.add(null);
            }

            comments.addAll(field.comments());
            section.setComments(key, comments);

            first = false;
        }
    }
    /** Top-level, non-internal settings for the mechanics GUI. */
    public static Map<String, Object> visibleValues(Record record) {
        Map<String, Object> values = new LinkedHashMap<>();
        for (ConfigField field : ConfigSchema.of(record.getClass()).fields()) {
            if (field.internal() || field.isSection()) continue;
            values.put(field.key(), read(record, field));
        }
        return values;
    }

    /** Serialize an actual config record, including nested records. */
    public static void write(Record record, ConfigurationSection section) {
        for (ConfigField field : ConfigSchema.of(record.getClass()).fields()) {
            Object value = read(record, field);
            if (field.isSection()) {
                ConfigurationSection nested = section.getConfigurationSection(field.key());
                if (nested == null) nested = section.createSection(field.key());
                write((Record) value, nested);
            } else {
                section.set(field.key(), ConfigTypeConverter.toYamlValue(value));
            }
        }
    }

    private static Object read(Record record, ConfigField field) {
        try {
            return field.component().getAccessor().invoke(record);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot read " + field.key(), e);
        }
    }
}
