package me.teakivy.teakstweaks.utils.config.gen;

import me.teakivy.teakstweaks.TeaksTweaks;
import me.teakivy.teakstweaks.utils.config.ConfigManager;
import java.nio.file.Path;
import java.util.List;

public final class ConfigurationLoader {

    private ConfigurationLoader() {}

    public record Prepared(MainConfig.Prepared main, List<ConfigManager.Prepared<?>> packs) {
        public void save() {
            packs.forEach(ConfigManager.Prepared::save);
            main.save();
        }

        public void apply() {
            packs.forEach(ConfigManager.Prepared::apply);
            main.apply();
        }
    }

    public static Prepared prepare() {
        TeaksTweaks plugin = TeaksTweaks.getInstance();
        Path folder = plugin.getDataFolder().toPath();
        String version = plugin.getPluginMeta().getVersion();

        ConfigMigrator.migrateIfNeeded(folder, version);
        return new Prepared(
                MainConfig.prepare(folder.resolve("config.yml"), version),
                ConfigManager.prepareAll(folder)
        );
    }

    public static void load() {
        Prepared prepared = prepare();
        prepared.save();
        prepared.apply();
    }
}
