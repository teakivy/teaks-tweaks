package me.teakivy.teakstweaks.utils.log;

import me.teakivy.teakstweaks.utils.config.gen.MainConfig;
import me.teakivy.teakstweaks.TeaksTweaks;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import me.teakivy.teakstweaks.utils.config.ConfigSchema;
import me.teakivy.teakstweaks.utils.register.TTPack;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;

public class PasteManager {

    public static String getPasteContent(String playerName, boolean includeLogs) {
        StringBuilder str = new StringBuilder();

        str.append("Teak's Tweaks Plugin Paste");

        str.append("\n\n");

        str.append("Plugin Version: ").append(TeaksTweaks.getInstance().getDescription().getVersion()).append("\n");
        str.append("Server Type: ").append(TeaksTweaks.getInstance().getServer().getName()).append("\n");
        str.append("Server Version: ").append(TeaksTweaks.getInstance().getServer().getVersion()).append("\n");
        str.append("Java Version: ").append(Runtime.version()).append("\n");
        str.append("Operating System: ").append(System.getProperty("os.name")).append(" (").append(System.getProperty("os.version")).append(")\n");

        str.append("\n\n");

        str.append("Config: ").append(uploadConfig(playerName)).append("\n");
        str.append("Config Version: ").append(MainConfig.internal().version()).append("\n");
        str.append("Config Generated: ").append(MainConfig.internal().createdVersion()).append("\n");
        str.append("Dev Mode: ").append(MainConfig.internal().devMode()).append("\n");

        str.append("\n\n");
        String uuid = "CONSOLE";
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (player.getName().equalsIgnoreCase(playerName)) {
                uuid = player.getUniqueId().toString();
                break;
            }
        }
        str.append("Uploaded By: ").append(playerName).append(" (").append(uuid).append(")").append("\n");

        str.append("\n\n");

        ArrayList<String> packs = TeaksTweaks.getInstance().getPacks();
        ArrayList<String> ctweaks = TeaksTweaks.getInstance().getCraftingTweaks();
        str.append("Enabled Packs (").append(packs.size()).append("): \n");
        str.append(arrayToString(packs)).append("\n");
        str.append("Enabled Crafting Tweaks (").append(ctweaks.size()).append("): \n");
        str.append(arrayToString(ctweaks)).append("\n");

        str.append("\n\n");

        ArrayList<String> plugins = new ArrayList<>();
        Plugin[] pluginList = Bukkit.getServer().getPluginManager().getPlugins();
        for (Plugin plugin : pluginList) {
            plugins.add(plugin.getName() + " v" + plugin.getDescription().getVersion());
        }
        str.append("Plugins (").append(plugins.size()).append("): \n");
        str.append(arrayToString(plugins)).append("\n");

        str.append("\n");

        if (includeLogs) {
            str.append("Logs: \n");
            str.append(Logger.getLogMessagesAsString());
        } else {
            str.append("Logs omitted.");
        }

        return str.toString();
    }

    public static String arrayToString(ArrayList<String> arr) {
        StringBuilder str = new StringBuilder();
        if (!arr.isEmpty()) {
            for (String s : arr) {
                str.append(" - ").append(s).append("\n");
            }
        }

        return str.toString();
    }

    public static String uploadConfig(String playerName) {
        try {
            String uuid = "CONSOLE";
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (player.getName().equalsIgnoreCase(playerName)) {
                    uuid = player.getUniqueId().toString();
                    break;
                }
            }
            String config = "# Teak's Tweaks Plugin Config" + "\n# Uploaded By: " + playerName + " (" + uuid + ")" + "\n\n" + getConfigFileAsString();
            return PasteUploader.uploadToPastebin(config, "Teak's Tweaks Config: " + playerName);
        } catch (IOException e) {
            e.printStackTrace();
            return "ERROR";
        }
    }

    public static String getConfigFileAsString() {
        Path folder = TeaksTweaks.getInstance().getDataFolder().toPath();
        StringBuilder content = new StringBuilder();
        try {
            content.append("# config.yml\n").append(Files.readString(folder.resolve("config.yml")));
            for (TTPack pack : TTPack.values()) {
                if (pack.getConfigType() == null) continue;
                String path = ConfigSchema.of(pack.getConfigType()).file();
                content.append("\n\n# ").append(path).append("\n");
                Path file = folder.resolve(path);
                if (Files.exists(file)) content.append(Files.readString(file));
                else content.append("# File not found");
            }
            return content.toString();
        } catch (IOException e) {
            e.printStackTrace();
            return "ERROR";
        }
    }
}
