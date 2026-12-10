package me.teakivy.teakstweaks.packs.armoredelytra;

import io.papermc.paper.datacomponent.DataComponentTypes;
import me.teakivy.teakstweaks.TeaksTweaks;
import me.teakivy.teakstweaks.packs.BasePack;
import me.teakivy.teakstweaks.utils.Base64Serializer;
import me.teakivy.teakstweaks.utils.ItemSerializer;
import me.teakivy.teakstweaks.utils.Key;
import me.teakivy.teakstweaks.utils.config.Config;
import me.teakivy.teakstweaks.utils.lang.TranslationManager;
import me.teakivy.teakstweaks.utils.permission.Permission;
import me.teakivy.teakstweaks.utils.register.TTPack;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.*;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.io.IOException;
import java.util.HashMap;

public class ArmoredElytra extends BasePack {

    public ArmoredElytra() {
        super(TTPack.ARMORED_ELYTRA, Material.ELYTRA);
    }

    @EventHandler(ignoreCancelled = true)
    public void onDrop(PlayerDropItemEvent event) {
        if (!Permission.ARMORED_ELYTRA_CREATE.check(event.getPlayer())) return;

        Item itemDrop = event.getItemDrop();
        Player player = event.getPlayer();

        if (!isChestplate(itemDrop.getItemStack().getType())) return;

        new BukkitRunnable() {
            @Override
            public void run() {
                if (itemDrop.isDead() || !itemDrop.isValid()) {
                    this.cancel();
                    return;
                }

                Material b = getBlockBelow(itemDrop.getLocation());
                if (b != Material.ANVIL && b != Material.CHIPPED_ANVIL && b != Material.DAMAGED_ANVIL) return;

                ItemStack chestplate = itemDrop.getItemStack();
                if (!isChestplate(chestplate.getType()) || chestplate.getAmount() != 1) return;

                for (Entity entity : itemDrop.getNearbyEntities(1, 1, 1)) {
                    if (entity.getType() != EntityType.ITEM) continue;

                    Item item = (Item) entity;
                    if (item.isDead() || !item.isValid()) continue;

                    ItemStack elytra = item.getItemStack();
                    if (elytra.getType() != Material.ELYTRA || elytra.getAmount() != 1) continue;
                    if (isArmoredElytra(elytra)) continue;

                    ItemStack newElytra = createArmoredElytra(elytra, chestplate);
                    Location location = item.getLocation();

                    location.getWorld().dropItem(location, newElytra).setVelocity(new Vector(0, 0, 0));
                    item.remove();
                    itemDrop.remove();

                    location.getWorld().spawnParticle(Particle.FLAME, location, 100, 0, 0, 0, .5);
                    player.playSound(player.getLocation(), Sound.BLOCK_ANVIL_USE, 1, 1);

                    this.cancel();
                    return;
                }
            }
        }.runTaskTimer(TeaksTweaks.getInstance(), 1L, 20L);
    }

    private Material getBlockBelow(Location location) {
        return location.add(0, -1, 0).getBlock().getType();
    }

    @EventHandler(ignoreCancelled = true)
    public void onElytraDrop(PlayerDropItemEvent event) {
        if (!Permission.ARMORED_ELYTRA_SEPARATE.check(event.getPlayer())) return;

        Item itemDrop = event.getItemDrop();
        Player player = event.getPlayer();
        if (!isArmoredElytra(itemDrop.getItemStack())) return;

        new BukkitRunnable() {
            @Override
            public void run() {
                if (itemDrop.isDead() || !itemDrop.isValid()) {
                    this.cancel();
                    return;
                }

                if (getBlockBelow(itemDrop.getLocation()) != Material.GRINDSTONE) return;

                Location location = itemDrop.getLocation();

                try {
                    if (separateArmoredElytra(itemDrop)) {
                        location.getWorld().spawnParticle(Particle.FLAME, location, 100, 0, 0, 0, .5);
                        player.playSound(player.getLocation(), Sound.BLOCK_GRINDSTONE_USE, 1, 1);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }

                this.cancel();
            }
        }.runTaskTimer(TeaksTweaks.getInstance(), 1L, 20L);
    }

    @EventHandler(ignoreCancelled = true)
    public void onBurn(EntityDamageEvent event) throws IOException {
        if (!(event.getEntity() instanceof Item item)) return;
        if (event.getCause() != EntityDamageEvent.DamageCause.FIRE &&
                event.getCause() != EntityDamageEvent.DamageCause.FIRE_TICK &&
                event.getCause() != EntityDamageEvent.DamageCause.LAVA) return;

        if (!isArmoredElytra(item.getItemStack())) return;

        if (separateArmoredElytra(item)) event.setCancelled(true);
    }

    private static boolean isArmoredElytra(ItemStack item) {
        return item.getType() == Material.ELYTRA && item.hasItemMeta() &&
                item.getItemMeta().getPersistentDataContainer().has(Key.get("armored_elytra"), PersistentDataType.STRING);
    }

    private boolean separateArmoredElytra(Item item) throws IOException {
        ItemStack itemStack = item.getItemStack();
        if (!isArmoredElytra(itemStack) || itemStack.getAmount() != 1) return false;

        ItemStack chestplate = getB64ChestplateFromArmoredElytra(itemStack);
        ItemStack elytra = getB64ElytraFromArmoredElytra(itemStack);

        if (chestplate == null || elytra == null) return false;
        if (!isChestplate(chestplate.getType()) || elytra.getType() != Material.ELYTRA) return false;

        Location location = item.getLocation();
        location.getWorld().dropItem(location, chestplate).setVelocity(new Vector(0, 0, 0));
        location.getWorld().dropItem(location, elytra).setVelocity(new Vector(0, 0, 0));
        item.remove();
        return true;
    }

    public boolean isChestplate(Material material) {
        return material.toString().toLowerCase().contains("chestplate");
    }

    private ItemStack createArmoredElytra(ItemStack elytra, ItemStack chestplate) {
        ItemStack item = new ItemStack(Material.ELYTRA);
        ItemMeta meta = item.getItemMeta();

        HashMap<Enchantment, Integer> enchantmentStorage = new HashMap<>();

        Component name = MiniMessage.miniMessage().deserialize(TranslationManager.getString(Config.getLanguage(), "armored_elytra.item_name"));
        if (chestplate.hasItemMeta()) {
            if (chestplate.getItemMeta().hasDisplayName()) {
                name = chestplate.getItemMeta().displayName();
            }
        }
        if (elytra.hasItemMeta()) {
            if (elytra.getItemMeta().hasDisplayName()) {
                name = elytra.getItemMeta().displayName();
            }
        }
        meta.displayName(name);

        NamespacedKey key = Key.get("armored_elytra");
        meta.getPersistentDataContainer().set(key, PersistentDataType.STRING, "true");

        NamespacedKey version_key = Key.get("version");
        meta.getPersistentDataContainer().set(version_key, PersistentDataType.INTEGER, 3);

        NamespacedKey chestplate_storage_key = Key.get("chestplate_storage");
        meta.getPersistentDataContainer().set(chestplate_storage_key, PersistentDataType.BYTE_ARRAY, ItemSerializer.toByteArray(chestplate));

        NamespacedKey elytra_storage_key = Key.get("elytra_storage");
        meta.getPersistentDataContainer().set(elytra_storage_key, PersistentDataType.BYTE_ARRAY, ItemSerializer.toByteArray(elytra));


        chestplate.getEnchantments().forEach((enchantment, integer) -> {
            if (!enchantmentStorage.containsKey(enchantment)) {
                enchantmentStorage.put(enchantment, integer);
            } else {
                if (enchantmentStorage.get(enchantment) < integer) {
                    enchantmentStorage.put(enchantment, integer);
                }
            }
        });

        elytra.getEnchantments().forEach((enchantment, integer) -> {
            if (!enchantmentStorage.containsKey(enchantment)) {
                enchantmentStorage.put(enchantment, integer);
            } else {
                if (enchantmentStorage.get(enchantment) < integer) {
                    enchantmentStorage.put(enchantment, integer);
                }
            }
        });

        enchantmentStorage.forEach((enchantment, integer) -> {
            meta.addEnchant(enchantment, integer, true);
        });
        int armor = 0;
        int toughness = 0;
        double knockbackResistance = 0;

        if (chestplate.getType() == Material.LEATHER_CHESTPLATE) armor = 3;
        if (chestplate.getType() == Material.COPPER_CHESTPLATE) armor = 4;
        if (chestplate.getType() == Material.CHAINMAIL_CHESTPLATE) armor = 5;
        if (chestplate.getType() == Material.IRON_CHESTPLATE) armor = 6;
        if (chestplate.getType() == Material.GOLDEN_CHESTPLATE) armor = 5;
        if (chestplate.getType() == Material.DIAMOND_CHESTPLATE) {
            armor = 8;
            toughness = 2;
        }
        if (chestplate.getType() == Material.NETHERITE_CHESTPLATE) {
            armor = 8;
            toughness = 3;
            knockbackResistance = .1;
        }
        if (armor != 0) {
            AttributeModifier modifierArmor = new AttributeModifier(Key.get("armor_attribute"), armor, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.CHEST);
            meta.addAttributeModifier(Attribute.ARMOR, modifierArmor);
        }
        if (toughness != 0) {
            AttributeModifier modifierToughness = new AttributeModifier(Key.get("armor_toughness_attribute"), toughness, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.CHEST);
            meta.addAttributeModifier(Attribute.ARMOR_TOUGHNESS, modifierToughness);
        }
        if (knockbackResistance != 0) {
            AttributeModifier modifierKnockback = new AttributeModifier(Key.get("knockback_resistance_attribute"), knockbackResistance, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.CHEST);
            meta.addAttributeModifier(Attribute.KNOCKBACK_RESISTANCE, modifierKnockback);
        }

        item.setItemMeta(meta);

        item = setArmoredElytraDurability(item, elytra, chestplate);

        return item;
    }

    public static ItemStack getB64ChestplateFromArmoredElytra(ItemStack elytra) throws IOException {
        if (!elytra.hasItemMeta()) return null;
        if (!elytra.getItemMeta().getPersistentDataContainer().has(Key.get("armored_elytra"), PersistentDataType.STRING)) return null;
        if (!elytra.getItemMeta().getPersistentDataContainer().has(Key.get("version"), PersistentDataType.INTEGER)) {
            String chestplate = elytra.getItemMeta().getPersistentDataContainer().get(Key.get("chestplate_storage"), PersistentDataType.STRING);
            return applyArmoredElytraDurability(deserializeItem(chestplate), elytra);
        }
        byte[] data = elytra.getItemMeta().getPersistentDataContainer().get(Key.get("chestplate_storage"), PersistentDataType.BYTE_ARRAY);
        if (data == null) return null;
        return applyArmoredElytraDurability(ItemSerializer.fromByteArray(data), elytra);
    }

    public static ItemStack getB64ElytraFromArmoredElytra(ItemStack elytra) throws IOException {
        if (!elytra.hasItemMeta()) return null;
        if (!elytra.getItemMeta().getPersistentDataContainer().has(Key.get("armored_elytra"), PersistentDataType.STRING)) return null;
        if (!elytra.getItemMeta().getPersistentDataContainer().has(Key.get("version"), PersistentDataType.INTEGER)) {
            String oldElytra = elytra.getItemMeta().getPersistentDataContainer().get(Key.get("elytra_storage"), PersistentDataType.STRING);
            return applyArmoredElytraDurability(deserializeItem(oldElytra), elytra);
        }
        byte[] data = elytra.getItemMeta().getPersistentDataContainer().get(Key.get("elytra_storage"), PersistentDataType.BYTE_ARRAY);
        if (data == null) return null;
        return applyArmoredElytraDurability(ItemSerializer.fromByteArray(data), elytra);
    }

    public static ItemStack deserializeItem(String serialized) throws IOException {
        if (serialized == null) return null;
        ItemStack[] items = Base64Serializer.itemStackArrayFromBase64(serialized);
        return items == null || items.length == 0 ? null : items[0];
    }

    private static int getMaxDurability(ItemStack item) {
        return Math.max(1, item.getDataOrDefault(DataComponentTypes.MAX_DAMAGE, (int) item.getType().getMaxDurability()));
    }

    private static ItemStack applyArmoredElytraDurability(ItemStack item, ItemStack armoredElytra) {
        if (item == null) return null;

        int maxDurability = getMaxDurability(item);
        int armoredMaxDurability = getMaxDurability(armoredElytra);
        int armoredDamage = armoredElytra.getDataOrDefault(DataComponentTypes.DAMAGE, 0);

        int damage = (int) (((long) armoredDamage * maxDurability + armoredMaxDurability - 1) / armoredMaxDurability);

        // Legacy items may not have initialized durability from both original items.
        int version = armoredElytra.getItemMeta().getPersistentDataContainer().getOrDefault(Key.get("version"), PersistentDataType.INTEGER, 1);
        if (version < 3) {
            damage = Math.max(damage, item.getDataOrDefault(DataComponentTypes.DAMAGE, 0));
        }

        item.setData(DataComponentTypes.DAMAGE, Math.clamp(damage, 0, maxDurability - 1));
        return item;
    }

    public ItemStack setArmoredElytraDurability(ItemStack item, ItemStack elytra, ItemStack chestplate) {
        int maxElytraDurability = getMaxDurability(elytra);
        int maxChestplateDurability = getMaxDurability(chestplate);

        boolean useChestplateDurability = getConfig().getBoolean("use-chestplate-durability", false);
        int maxDurability = useChestplateDurability ? maxChestplateDurability : maxElytraDurability;

        int elytraDamage = elytra.getDataOrDefault(DataComponentTypes.DAMAGE, 0);
        int chestplateDamage = chestplate.getDataOrDefault(DataComponentTypes.DAMAGE, 0);

        double elytraPercent = Math.clamp(1.0 - (double) elytraDamage / maxElytraDurability, 0.0, 1.0);
        double chestplatePercent = Math.clamp(1.0 - (double) chestplateDamage / maxChestplateDurability, 0.0, 1.0);

        double averagePercent = (elytraPercent + chestplatePercent) / 2.0;
        int damage = (int) Math.round(maxDurability * (1.0 - averagePercent));

        item.setData(DataComponentTypes.MAX_DAMAGE, maxDurability);
        item.setData(DataComponentTypes.DAMAGE, Math.clamp(damage, 0, maxDurability - 1));

        return item;
    }

}
