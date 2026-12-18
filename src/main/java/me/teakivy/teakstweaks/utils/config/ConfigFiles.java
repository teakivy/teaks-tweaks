package me.teakivy.teakstweaks.utils.config;

import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public final class ConfigFiles {

    private ConfigFiles() {}

    public static YamlConfiguration read(Path path) {
        YamlConfiguration yaml = new YamlConfiguration();
        try {
            if (Files.exists(path)) yaml.load(path.toFile());
            return yaml;
        } catch (IOException | InvalidConfigurationException e) {
            throw new IllegalStateException("Failed to read " + path, e);
        }
    }

    public static void write(Path path, YamlConfiguration yaml) {
        try {
            Path absolute = path.toAbsolutePath();
            Files.createDirectories(absolute.getParent());
            String content = yaml.saveToString();
            if (Files.exists(absolute) && Files.readString(absolute, StandardCharsets.UTF_8).equals(content)) return;

            Path temporary = Files.createTempFile(absolute.getParent(), ".config-", ".tmp");
            try {
                Files.writeString(temporary, content, StandardCharsets.UTF_8);
                replace(temporary, absolute);
            } finally {
                Files.deleteIfExists(temporary);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to write " + path, e);
        }
    }

    public static void replace(Path source, Path target) throws IOException {
        try {
            Files.move(source, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException e) {
            Files.move(source, target, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
