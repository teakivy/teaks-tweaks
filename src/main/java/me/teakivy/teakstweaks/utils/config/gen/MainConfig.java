package me.teakivy.teakstweaks.utils.config.gen;

import me.teakivy.teakstweaks.TeaksTweaks;
import me.teakivy.teakstweaks.utils.config.ConfigDeserializer;
import me.teakivy.teakstweaks.utils.config.ConfigFiles;
import me.teakivy.teakstweaks.utils.config.ConfigSchema;
import me.teakivy.teakstweaks.utils.config.ConfigSerializer;
import me.teakivy.teakstweaks.utils.register.TTPack;
import me.teakivy.teakstweaks.utils.register.TTCraftingTweak;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import java.io.BufferedReader;
import java.nio.file.Path;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class MainConfig {

    private static volatile State state;

    public record State(
            PluginSettings settings,
            InternalSettings internal,
            Map<String, Boolean> packs,
            Map<String, Boolean> craftingTweaks
    ) {}

    public record Prepared(Path file, YamlConfiguration yaml, State state) {
        public void save() { ConfigFiles.write(file, yaml); }
        public void apply() { MainConfig.state = state; }
    }

    private MainConfig() {}

    public static void writeDefaults(
            YamlConfiguration yaml,
            String version
    ) {
        YamlConfiguration comments = loadComments();
        yaml.options().setHeader(loadHeader());

        ConfigurationSection settings =
                getOrCreateSection(yaml, "settings");

        yaml.setComments("settings", List.of("Plugin Settings"));
        ConfigSerializer.writeDefaults(
                ConfigSchema.of(PluginSettings.class),
                settings
        );

        ConfigurationSection packs =
                getOrCreateSection(yaml, "packs");

        yaml.setComments("packs", List.of("Packs"));
        for (TTPack pack : TTPack.values()) {
            List<String> description = new ArrayList<>(
                    comments.getStringList("packs." + pack.getKey())
            );

            Class<?> configType = pack.getConfigType();

            if (configType != null) {
                ConfigSchema schema = ConfigSchema.of(configType);

                if (schema.file() != null) {
                    description.add("Additional config: /" + schema.file());
                }
            }

            writeToggle(packs, pack.getKey(), description);
        }

        ConfigurationSection craftingTweaks =
                getOrCreateSection(yaml, "crafting-tweaks");

        yaml.setComments("crafting-tweaks", List.of("Crafting Tweaks"));
        for (TTCraftingTweak tweak : TTCraftingTweak.values()) {
            writeToggle(
                    craftingTweaks,
                    tweak.getKey(),
                    comments.getStringList(
                            "crafting-tweaks." + tweak.getKey()
                    )
            );
        }

        ConfigurationSection internal =
                getOrCreateSection(yaml, "config");

        yaml.setComments("config", List.of("Internal Settings"));
        if (!internal.isSet("created-version")) {
            internal.set("created-version", version);
        }

        internal.set("version", version);

        ConfigSerializer.writeDefaults(
                ConfigSchema.of(InternalSettings.class),
                internal
        );
    }

    public static void load(File file, String version) {
        Prepared prepared = prepare(file.toPath(), version);
        prepared.save();
        prepared.apply();
    }

    public static Prepared prepare(Path file, String version) {
        return prepare(file, ConfigFiles.read(file), version);
    }

    public static Prepared prepare(Path file, YamlConfiguration yaml, String version) {
        try {
            writeDefaults(yaml, version);
            State next = new State(
                    ConfigDeserializer.deserialize(PluginSettings.class, yaml.getConfigurationSection("settings")),
                    ConfigDeserializer.deserialize(InternalSettings.class, yaml.getConfigurationSection("config")),
                    readToggles(yaml.getConfigurationSection("packs")),
                    readToggles(yaml.getConfigurationSection("crafting-tweaks"))
            );
            return new Prepared(file, yaml, next);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(file + ": " + e.getMessage(), e);
        }
    }

    private static List<String> loadHeader() {
        try (InputStream stream = TeaksTweaks.getInstance().getResource("config-header.txt")) {
            if (stream == null) throw new IllegalStateException("Missing config-header.txt");
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                return reader.lines().toList();
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load config header", e);
        }
    }

    private static YamlConfiguration loadComments() {
        YamlConfiguration yaml = new YamlConfiguration();

        try (InputStream stream = TeaksTweaks.getInstance()
                .getResource("pack-comments.yml")) {

            if (stream == null) {
                throw new IllegalStateException(
                        "Missing pack-comments.yml"
                );
            }

            try (InputStreamReader reader = new InputStreamReader(
                    stream, StandardCharsets.UTF_8
            )) {
                yaml.load(reader);
            }

            return yaml;

        } catch (IOException | InvalidConfigurationException e) {
            throw new IllegalStateException(
                    "Failed to load pack comments", e
            );
        }
    }

    private static Map<String, Boolean> readToggles(
            ConfigurationSection section
    ) {
        Map<String, Boolean> toggles = new HashMap<>();

        for (String key : section.getKeys(false)) {
            if (!section.isBoolean(key)) {
                throw new IllegalArgumentException(
                        "Invalid toggle: "
                                + section.getCurrentPath() + "." + key
                );
            }

            toggles.put(key, section.getBoolean(key));
        }

        return Map.copyOf(toggles);
    }

    private static void writeToggle(
            ConfigurationSection section,
            String key,
            List<String> description
    ) {
        if (!section.isSet(key)) {
            section.set(key, false);
        }

        if (!section.isBoolean(key)) {
            throw new IllegalArgumentException(
                    "Expected boolean at "
                            + section.getCurrentPath() + "." + key
            );
        }

        if (!description.isEmpty()) {
            List<String> comments = new ArrayList<>();

            comments.add(null);
            comments.addAll(description);

            section.setComments(key, comments);
        }
    }

    private static ConfigurationSection getOrCreateSection(
            ConfigurationSection parent,
            String key
    ) {
        ConfigurationSection section =
                parent.getConfigurationSection(key);

        if (section != null) {
            return section;
        }

        if (parent.isSet(key)) {
            throw new IllegalArgumentException(
                    "Expected configuration section: " + key
            );
        }

        return parent.createSection(key);
    }

    private static State state() {
        State current = state;

        if (current == null) {
            throw new IllegalStateException(
                    "Main configuration has not been loaded"
            );
        }

        return current;
    }

    public static PluginSettings settings() {
        return state().settings();
    }

    public static InternalSettings internal() {
        return state().internal();
    }

    public static boolean isPackEnabled(String key) {
        return state().packs().getOrDefault(key, false);
    }

    public static boolean isCraftingTweakEnabled(String key) {
        return state().craftingTweaks().getOrDefault(key, false);
    }
}