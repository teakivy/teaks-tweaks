package me.teakivy.teakstweaks.packs.dragondrops;

import me.teakivy.teakstweaks.packs.ConfigurablePack;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;

public class DragonDrops extends ConfigurablePack<DragonDropsConfig> {

    public DragonDrops() {
        super(TTPack.DRAGON_DROPS, Material.DRAGON_EGG);
    }

    @EventHandler
    public void dragonKill(EntityDeathEvent event) {
        Entity entity = event.getEntity();
        if (entity.getType() == EntityType.ENDER_DRAGON) {
            event.getDrops().clear();
            if (config().elytra().drop() && shouldDrop(config().elytra().chance())) {
                event.getDrops().add(new ItemStack(Material.ELYTRA));
            }
            if (config().dragonEgg().drop() && shouldDrop(config().dragonEgg().chance())) {
                event.getDrops().add(new ItemStack(Material.DRAGON_EGG));
            }
        }
    }

    public boolean shouldDrop(int chance) {
        int random = (int) (Math.random() * 100) + 1;
        return random <= chance;
    }
}
