package me.teakivy.teakstweaks.packs;

import me.teakivy.teakstweaks.utils.config.ConfigHandle;
import me.teakivy.teakstweaks.utils.config.ConfigManager;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.Material;

public class ConfigurablePack<T extends Record> extends BasePack {

    private final ConfigHandle<T> config;

    @SuppressWarnings("unchecked")
    public ConfigurablePack(TTPack pack, Material material) {
        super(pack, material);

        if (pack.getConfigType() == null) {
            throw new IllegalStateException(
                    "Missing configuration type for " + pack.getKey()
            );
        }

        this.config = ConfigManager.get(
                (Class<T>) pack.getConfigType()
        );
    }

    public final T config() {
        return config.get();
    }

    public static <T extends Record> T config(Class<T> type) {
        return ConfigManager.get(type).get();
    }
}