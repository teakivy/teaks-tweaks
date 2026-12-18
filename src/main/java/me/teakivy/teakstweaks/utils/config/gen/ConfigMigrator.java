package me.teakivy.teakstweaks.utils.config.gen;

import me.teakivy.teakstweaks.TeaksTweaks;
import me.teakivy.teakstweaks.utils.config.ConfigFiles;
import me.teakivy.teakstweaks.utils.config.ConfigManager;
import me.teakivy.teakstweaks.utils.config.ConfigSchema;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** One-time conversion from nested pack/tweak sections to the split layout. */
public final class ConfigMigrator {

    private ConfigMigrator() {}

    public static void migrateIfNeeded(Path folder, String version) {
        Path mainFile = folder.resolve("config.yml");
        if (!Files.exists(mainFile)) return;

        YamlConfiguration legacy = ConfigFiles.read(mainFile);
        ConfigurationSection oldPacks = legacy.getConfigurationSection("packs");
        ConfigurationSection oldTweaks = legacy.getConfigurationSection("crafting-tweaks");
        if (!hasNestedToggles(oldPacks) && !hasNestedToggles(oldTweaks)) return;

        if ((legacy.isSet("packs") && oldPacks == null)
                || (legacy.isSet("crafting-tweaks") && oldTweaks == null)) {
            throw new IllegalArgumentException("Expected packs and crafting-tweaks sections in " + mainFile);
        }

        YamlConfiguration main = new YamlConfiguration();
        copyValues(legacy, main, Set.of("packs", "crafting-tweaks"));
        flatten(oldPacks, main.createSection("packs"));
        flatten(oldTweaks, main.createSection("crafting-tweaks"));

        // Merge existing split files, favoring the original config.yml for overlapping options.
        // Unrecognized legacy data is retained in the original backup.
        List<ConfigManager.Prepared<?>> configs = new ArrayList<>();
        for (TTPack pack : TTPack.values()) {
            Class<? extends Record> type = pack.getConfigType();
            if (type == null) continue;
            Path file = folder.resolve(ConfigSchema.of(type).file());
            YamlConfiguration yaml = ConfigFiles.read(file);
            ConfigurationSection old = oldPacks == null ? null : oldPacks.getConfigurationSection(pack.getKey());
            if (old != null) {
                copyValues(old, yaml, Set.of("enabled"));
                migrateAliases(pack.getKey(), yaml);
            }
            configs.add(ConfigManager.prepare(type, file, yaml));
        }

        MainConfig.Prepared preparedMain = MainConfig.prepare(mainFile, main, version);

        // Only after every file validates, back up originals and install the split files.
        // config.yml is replaced last, so an interrupted migration can safely retry.
        try {
            Path backup = Files.createTempDirectory(folder, "config-legacy-");
            Files.copy(mainFile, backup.resolve("config.yml"));
            for (ConfigManager.Prepared<?> config : configs) {
                Path file = config.file();
                if (Files.exists(file)) {
                    Path destination = backup.resolve(folder.relativize(file));
                    Files.createDirectories(destination.getParent());
                    Files.copy(file, destination);
                }
            }
            configs.forEach(ConfigManager.Prepared::save);
            preparedMain.save();
            TeaksTweaks.getInstance().getLogger().info("Migrated configuration. Original files saved in " + backup.getFileName());
        } catch (IOException e) {
            throw new IllegalStateException("Failed to migrate configuration", e);
        }
    }

    private static boolean hasNestedToggles(ConfigurationSection section) {
        return section != null && section.getKeys(false).stream().anyMatch(section::isConfigurationSection);
    }

    private static void flatten(ConfigurationSection source, ConfigurationSection target) {
        if (source == null) return;
        for (String key : source.getKeys(false)) {
            if (source.isBoolean(key)) {
                target.set(key, source.getBoolean(key));
                continue;
            }

            ConfigurationSection old = source.getConfigurationSection(key);
            if (old == null || (old.isSet("enabled") && !old.isBoolean("enabled"))) {
                throw new IllegalArgumentException("Invalid toggle: " + source.getCurrentPath() + "." + key);
            }
            target.set(key, old.getBoolean("enabled", false));
        }
    }

    private static void copyValues(ConfigurationSection source, ConfigurationSection target, Set<String> excluded) {
        for (String key : source.getKeys(false)) {
            if (excluded.contains(key)) continue;
            Object value = source.get(key);
            if (value instanceof ConfigurationSection child) {
                ConfigurationSection destination = target.getConfigurationSection(key);
                if (destination == null) destination = target.createSection(key);
                copyValues(child, destination, Set.of());
            } else {
                target.set(key, value);
            }
        }
    }

    private static void migrateAliases(String key, YamlConfiguration yaml) {
        if (key.equals("custom-nether-portals")) rename(yaml, "minumum-portal-size", "minimum-portal-size");
        if (key.equals("fast-leaf-decay")) rename(yaml, "play-sound", "play-sounds");
    }

    private static void rename(ConfigurationSection section, String oldKey, String newKey) {
        if (!section.isSet(oldKey)) return;
        // The old code read these misspelled keys, so an explicit legacy override takes precedence.
        section.set(newKey, section.get(oldKey));
        section.set(oldKey, null);
    }
}
