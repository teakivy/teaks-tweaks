package me.teakivy.teakstweaks.utils.config;

import me.teakivy.teakstweaks.TeaksTweaks;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.configuration.file.YamlConfiguration;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class ConfigManager {

    private static final Map<Class<?>, ConfigHandle<?>> handles = new ConcurrentHashMap<>();

    private ConfigManager() {}

    public record Prepared<T>(Class<T> type, Path file, YamlConfiguration yaml, T value) {
        public void save() {
            ConfigFiles.write(file, yaml);
        }

        public void apply() {
            ConfigManager.publish(type, value);
        }
    }

    /** Validate every pack before publishing any values or unregistering packs. */
    public static List<Prepared<?>> prepareAll(Path folder) {
        List<Prepared<?>> configs = new ArrayList<>();
        Set<Path> files = new HashSet<>();
        for (TTPack pack : TTPack.values()) {
            Class<? extends Record> type = pack.getConfigType();
            if (type == null) continue;
            Prepared<?> prepared = prepare(type, folder);
            if (!files.add(prepared.file())) {
                throw new IllegalArgumentException("Duplicate config file: " + prepared.file());
            }
            configs.add(prepared);
        }
        return List.copyOf(configs);
    }

    public static <T> Prepared<T> prepare(Class<T> type, Path folder) {
        ConfigSchema schema = ConfigSchema.of(type);
        if (schema.file() == null) {
            throw new IllegalArgumentException(type.getSimpleName() + " is missing @Config");
        }
        Path base = folder.toAbsolutePath().normalize();
        Path file = base.resolve(schema.file()).normalize();
        if (!file.startsWith(base)) {
            throw new IllegalArgumentException("Config path is outside the data folder: " + schema.file());
        }

        return prepare(type, file, ConfigFiles.read(file));
    }

    public static <T> Prepared<T> prepare(Class<T> type, Path file, YamlConfiguration yaml) {
        ConfigSchema schema = ConfigSchema.of(type);
        try {
            yaml.options().setHeader(schema.comments());
            ConfigSerializer.writeDefaults(schema, yaml);
            T value = ConfigDeserializer.deserialize(type, yaml);
            return new Prepared<>(type, file, yaml, value);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(file + ": " + e.getMessage(), e);
        }
    }

    public static <T> ConfigHandle<T> register(Class<T> type) {
        if (handles.containsKey(type)) return get(type);
        Prepared<T> prepared = prepare(type, TeaksTweaks.getInstance().getDataFolder().toPath());
        prepared.save();
        prepared.apply();
        return get(type);
    }

    @SuppressWarnings("unchecked")
    public static <T> ConfigHandle<T> get(Class<T> type) {
        ConfigHandle<?> handle = handles.get(type);
        if (handle == null) {
            throw new IllegalStateException(type.getSimpleName() + " is not registered");
        }
        return (ConfigHandle<T>) handle;
    }

    private static <T> void publish(Class<T> type, T value) {
        if (handles.containsKey(type)) get(type).update(value);
        else handles.put(type, new ConfigHandle<>(value));
    }

    public static <T> void reload(Class<T> type) {
        get(type);
        Prepared<T> prepared = prepare(type, TeaksTweaks.getInstance().getDataFolder().toPath());
        prepared.save();
        prepared.apply();
    }
}
