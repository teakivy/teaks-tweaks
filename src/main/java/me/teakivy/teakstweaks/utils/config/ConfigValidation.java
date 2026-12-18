package me.teakivy.teakstweaks.utils.config;

import me.teakivy.teakstweaks.utils.config.validation.ConfigValidator;

public final class ConfigValidation {

    private ConfigValidation() {}

    public static void validateField(ConfigField field, Object value) {
        validateRange(field, value);
        validateCustom(field.validator(), value, field.key());
    }

    public static void validateRecord(ConfigSchema schema, Object value) {
        validateCustom(
                schema.validator(),
                value,
                schema.type().getSimpleName()
        );
    }

    private static void validateRange(ConfigField field, Object value) {
        if (!(value instanceof Number number)) return;

        double numeric = number.doubleValue();

        if (!Double.isFinite(numeric)
                || numeric < field.min()
                || numeric > field.max()) {
            throw new IllegalArgumentException(
                    field.key() + " must be between "
                            + field.min() + " and " + field.max()
            );
        }
    }

    @SuppressWarnings("unchecked")
    private static void validateCustom(
            Class<? extends ConfigValidator<?>> type,
            Object value,
            String name
    ) {
        if (type == null) return;

        try {
            ConfigValidator<Object> validator =
                    (ConfigValidator<Object>) type
                            .getDeclaredConstructor()
                            .newInstance();

            validator.validate(value);

        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(
                    "Failed to instantiate validator for " + name, e
            );
        } catch (ClassCastException e) {
            throw new IllegalStateException(
                    "Incompatible validator type for " + name, e
            );
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    name + ": " + e.getMessage(), e
            );
        }
    }
}