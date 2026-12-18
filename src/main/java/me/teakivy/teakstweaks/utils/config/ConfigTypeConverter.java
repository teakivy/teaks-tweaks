package me.teakivy.teakstweaks.utils.config;

import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public final class ConfigTypeConverter {

    private ConfigTypeConverter() {}

    public static Object parseDefault(ConfigField field) {
        String value = field.defaultValue();
        Class<?> type = field.type();

        if (value == null) {
            throw new IllegalArgumentException(
                    "Missing default for " + field.key()
            );
        }

        try {
            Object parsed;

            if (type == String.class || type.isEnum()) {
                parsed = value;
            } else if (type == boolean.class || type == Boolean.class) {
                if (!value.equalsIgnoreCase("true")
                        && !value.equalsIgnoreCase("false")) {
                    throw new IllegalArgumentException("Invalid boolean");
                }

                parsed = Boolean.parseBoolean(value);
            } else if (type == int.class || type == Integer.class) {
                parsed = Integer.parseInt(value);
            } else if (type == long.class || type == Long.class) {
                parsed = Long.parseLong(value);
            } else if (type == double.class || type == Double.class) {
                parsed = Double.parseDouble(value);
            } else if (type == float.class || type == Float.class) {
                parsed = Float.parseFloat(value);
            } else if (type == List.class) {
                parsed = parseList(value);
            } else {
                throw new IllegalArgumentException(
                        "Unsupported type: " + type.getName()
                );
            }

            return convert(field, parsed);

        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Invalid default for " + field.key(), e
            );
        }
    }

    public static Object convert(ConfigField field, Object value) {
        try {
            return convert(field.component().getGenericType(), value);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Invalid value for " + field.key()
                            + ": " + e.getMessage(), e
            );
        }
    }

    private static Object convert(Type type, Object value) {
        if (type instanceof ParameterizedType parameterized) {
            if (parameterized.getRawType() == List.class) {
                if (!(value instanceof List<?> list)) {
                    throw new IllegalArgumentException("Expected a list");
                }

                Type elementType =
                        parameterized.getActualTypeArguments()[0];

                List<Object> converted = new ArrayList<>();

                for (Object element : list) {
                    converted.add(convert(elementType, element));
                }

                return List.copyOf(converted);
            }
        }

        if (!(type instanceof Class<?> clazz)) {
            throw new IllegalArgumentException(
                    "Unsupported type: " + type
            );
        }

        if (clazz.isEnum() && value instanceof String string) {
            for (Object constant : clazz.getEnumConstants()) {
                Enum<?> enumValue = (Enum<?>) constant;

                if (enumValue.name().equalsIgnoreCase(string)) {
                    return enumValue;
                }
            }

            throw new IllegalArgumentException(
                    "Unknown " + clazz.getSimpleName() + ": " + string
            );
        }

        if (clazz == String.class && value instanceof String) {
            return value;
        }

        if ((clazz == boolean.class || clazz == Boolean.class)
                && value instanceof Boolean) {
            return value;
        }

        if ((clazz == int.class || clazz == Integer.class)
                && value instanceof Integer) {
            return value;
        }

        if (value instanceof Number number) {
            if (clazz == double.class || clazz == Double.class) {
                double result = number.doubleValue();

                if (!Double.isFinite(result)) {
                    throw new IllegalArgumentException(
                            "Expected a finite number"
                    );
                }

                return result;
            }

            if (clazz == float.class || clazz == Float.class) {
                float result = number.floatValue();

                if (!Float.isFinite(result)) {
                    throw new IllegalArgumentException(
                            "Expected a finite number"
                    );
                }

                return result;
            }

            if ((clazz == long.class || clazz == Long.class)
                    && (value instanceof Integer
                    || value instanceof Long)) {
                return number.longValue();
            }
        }

        throw new IllegalArgumentException(
                "Expected " + clazz.getSimpleName()
                        + ", got "
                        + (value == null ? "null"
                        : value.getClass().getSimpleName())
        );
    }

    private static List<?> parseList(String value) {
        YamlConfiguration yaml = new YamlConfiguration();

        try {
            yaml.loadFromString("value: " + value);
        } catch (InvalidConfigurationException e) {
            throw new IllegalArgumentException("Invalid list", e);
        }

        List<?> list = yaml.getList("value");

        if (list == null) {
            throw new IllegalArgumentException("Expected a list");
        }

        return list;
    }

    public static Object toYamlValue(Object value) {
        if (value instanceof Enum<?> enumValue) {
            return enumValue.name();
        }

        if (value instanceof List<?> list) {
            return list.stream()
                    .map(ConfigTypeConverter::toYamlValue)
                    .toList();
        }

        return value;
    }
}