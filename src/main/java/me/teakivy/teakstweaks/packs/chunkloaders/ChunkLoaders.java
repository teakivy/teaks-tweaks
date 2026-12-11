package me.teakivy.teakstweaks.packs.chunkloaders;

import me.teakivy.teakstweaks.packs.BasePack;
import me.teakivy.teakstweaks.utils.config.Config;
import me.teakivy.teakstweaks.utils.permission.Permission;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.Material;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.World;
import org.bukkit.Location;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.event.world.WorldLoadEvent;
import java.io.File;
import java.io.IOException;
import java.util.*;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

public class ChunkLoaders extends BasePack {

    private final Set<Loader> loaders = new HashSet<>();
    private final Set<Chunk> tickets = new HashSet<>();

    private record Loader(UUID world, int x, int y, int z) {
        static Loader of(Block block) {
            return new Loader(block.getWorld().getUID(), block.getX(), block.getY(), block.getZ());
        }
        String serialize() { return world + "," + x + "," + y + "," + z; }
        static Loader deserialize(String value) {
            String[] parts = value.split(",");
            return new Loader(UUID.fromString(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]), Integer.parseInt(parts[3]));
        }
    }

    private File dataFile() { return new File(getPlugin().getDataFolder(), "data/chunk-loaders.yml"); }

    private void saveLoaders() {
        YamlConfiguration data = new YamlConfiguration();
        data.set("loaders", loaders.stream().map(Loader::serialize).sorted().toList());
        try { data.save(dataFile()); }
        catch (IOException e) { throw new IllegalStateException("Could not save chunk loaders", e); }
    }

    @Override
    protected void onEnable() {
        YamlConfiguration data = new YamlConfiguration();
        if (dataFile().exists()) {
            try { data.load(dataFile()); }
            catch (IOException | org.bukkit.configuration.InvalidConfigurationException e) {
                throw new IllegalStateException("Could not read chunk loaders", e);
            }
        }
        for (String value : data.getStringList("loaders")) {
            loaders.add(Loader.deserialize(value));
        }
        for (World world : Bukkit.getWorlds()) activateWorld(world);
        saveLoaders();
    }

    @EventHandler
    public void onWorldLoad(WorldLoadEvent event) {
        activateWorld(event.getWorld());
        saveLoaders();
    }

    private void activateWorld(World world) {
        // Migrate only legacy forced chunks with TT's original lodestone marker.
        for (Chunk chunk : world.getForceLoadedChunks()) {
            boolean legacy = false;
            for (Entity entity : chunk.getEntities()) {
                if (!(entity instanceof Marker) || !entity.getScoreboardTags().contains("loaded")) continue;
                Block block = entity.getLocation().subtract(.5, 1, .5).getBlock();
                if (block.getType() != Material.LODESTONE) continue;
                loaders.add(Loader.of(block));
                legacy = true;
            }
            if (legacy) {
                // Persist before releasing the old force-load flag.
                saveLoaders();
                addTicket(chunk);
                chunk.setForceLoaded(false);
            }
        }
        for (Loader loader : new HashSet<>(loaders)) {
            if (!loader.world().equals(world.getUID())) continue;
            Block block = world.getBlockAt(loader.x(), loader.y(), loader.z());
            Chunk chunk = block.getChunk();
            addTicket(chunk);
            boolean markerExists = world.getNearbyEntities(block.getLocation().add(.5, 1, .5), .15, .15, .15).stream()
                    .anyMatch(entity -> entity instanceof Marker && entity.getScoreboardTags().contains("loaded"));
            if (block.getType() != Material.LODESTONE || !markerExists) {
                loaders.remove(loader);
                removeUnusedTicket(chunk);
            }
        }
    }

    private void addTicket(Chunk chunk) {
        if (tickets.add(chunk)) chunk.addPluginChunkTicket(getPlugin());
    }

    private void removeUnusedTicket(Chunk chunk) {
        boolean used = loaders.stream().anyMatch(loader -> loader.world().equals(chunk.getWorld().getUID())
                && (loader.x() >> 4) == chunk.getX() && (loader.z() >> 4) == chunk.getZ());
        if (!used && tickets.remove(chunk)) chunk.removePluginChunkTicket(getPlugin());
    }

    @Override
    protected void onDisable() {
        for (Chunk chunk : tickets) chunk.removePluginChunkTicket(getPlugin());
        tickets.clear();
    }

    public ChunkLoaders() {
        super(TTPack.CHUNK_LOADERS, Material.LODESTONE);
    }

    @EventHandler
    public void onItemDrop(PlayerDropItemEvent event) {
        if (!Permission.CHUNK_LOADERS.check(event.getPlayer())) return;

        Item item = event.getItemDrop();
        if (!item.getItemStack().getType().toString().equalsIgnoreCase(getConfig().getString("cost"))) return;

        runTaskTimer(new BukkitRunnable() {
            @Override
            public void run() {
                if (!event.getItemDrop().isValid() || event.getItemDrop().isDead()) { this.cancel(); return; }
                Block block = item.getLocation().add(0, -0.5, 0).getBlock();
                if (block.getType() != Material.LODESTONE) return;
                if (block.getChunk().isForceLoaded() || tickets.contains(block.getChunk())) {
                    this.cancel();
                    event.getPlayer().sendMessage(getText("already_loaded"));
                    return;
                }

                if (event.getItemDrop().isDead() || event.getItemDrop().getItemStack().getAmount() < 1) {
                    this.cancel();
                    return;
                }

                addTicket(block.getChunk());
                Marker marker = (Marker) block.getWorld().spawnEntity(block.getLocation().add(.5, 1, .5), EntityType.MARKER);
                marker.addScoreboardTag("loaded");
                loaders.add(Loader.of(block));
                try { saveLoaders(); }
                catch (RuntimeException failure) {
                    loaders.remove(Loader.of(block));
                    marker.remove();
                    removeUnusedTicket(block.getChunk());
                    this.cancel();
                    throw failure;
                }

                if (Config.getBoolean("packs.chunk-loaders.show-particles")) {
                    marker.getWorld().spawnParticle(Particle.FLAME, item.getLocation(), 100, 0, 0, 0, .5);
                }

                ItemStack newItem = item.getItemStack().clone();
                newItem.setAmount(newItem.getAmount() - 1);
                item.setItemStack(newItem);

                event.getPlayer().sendMessage(getText("loaded"));

                if (event.getItemDrop().isDead() || event.getItemDrop().getItemStack().getAmount() < 1) this.cancel();
            }
        }, 1L, 20L);
    }

    @EventHandler(ignoreCancelled = true, priority = org.bukkit.event.EventPriority.MONITOR)
    public void onBreak(BlockBreakEvent event) {
        if (event.getBlock().getType() != Material.LODESTONE) return;
        Block block = event.getBlock();

        for (Entity nearbyEntity : block.getWorld().getNearbyEntities(block.getLocation().add(.5, 1, .5), .1, .1, .1)) {
            if (!nearbyEntity.getScoreboardTags().contains("loaded") || nearbyEntity.getType() != EntityType.MARKER) continue;

            loaders.remove(Loader.of(block));
            saveLoaders();
            nearbyEntity.remove();
            removeUnusedTicket(block.getChunk());
            return;
        }
    }

}
