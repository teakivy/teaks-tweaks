package me.teakivy.teakstweaks.packs.spectatorconduitpower;

import me.teakivy.teakstweaks.packs.ConfigurablePack;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class SpectatorConduitPower extends ConfigurablePack<SpectatorConduitPowerConfig> {

    public SpectatorConduitPower() {
        super(TTPack.SPECTATOR_CONDUIT_POWER, Material.HEART_OF_THE_SEA);
    }

    private static final PotionEffectType EFFECT = PotionEffectType.CONDUIT_POWER;
    private static org.bukkit.NamespacedKey ownershipKey() {
        return me.teakivy.teakstweaks.utils.Key.get("spectatorconduitpower_effect");
    }

    public static void enableEffect(Player player) {
        if (player.hasPotionEffect(EFFECT)) return;
        if (player.addPotionEffect(new PotionEffect(EFFECT, PotionEffect.INFINITE_DURATION, 0, false, true))) {
            player.getPersistentDataContainer().set(ownershipKey(), org.bukkit.persistence.PersistentDataType.BOOLEAN, true);
        }
    }

    public static void disableEffect(Player player) {
        var data = player.getPersistentDataContainer();
        if (!data.has(ownershipKey())) return;
        PotionEffect effect = player.getPotionEffect(EFFECT);
        if (effect != null && effect.getDuration() == PotionEffect.INFINITE_DURATION && effect.getAmplifier() == 0)
            player.removePotionEffect(EFFECT);
        data.remove(ownershipKey());
    }

    @Override
    protected void onEnable() {
        for (Player player : org.bukkit.Bukkit.getOnlinePlayers()) applySetting(player);
    }

    @Override
    protected void onDisable() {
        for (Player player : org.bukkit.Bukkit.getOnlinePlayers()) disableEffect(player);
    }

    private void applySetting(Player player) {
        if (config().autoEnable() && player.getGameMode() == GameMode.SPECTATOR) enableEffect(player);
        else disableEffect(player);
    }

    @EventHandler(ignoreCancelled = true, priority = org.bukkit.event.EventPriority.MONITOR)
    public void changeGameMode(PlayerGameModeChangeEvent event) {
        runTask(() -> applySetting(event.getPlayer()));
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        applySetting(event.getPlayer());
    }

    @EventHandler
    public void onQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        disableEffect(event.getPlayer());
    }
}
