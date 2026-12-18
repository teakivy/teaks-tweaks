package me.teakivy.teakstweaks.packs.instamine;

import me.teakivy.teakstweaks.packs.ConfigurablePack;
import me.teakivy.teakstweaks.utils.permission.Permission;
import me.teakivy.teakstweaks.utils.register.TTPack;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockDamageEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import java.util.HashSet;

public class InstaMine extends ConfigurablePack<InstaMineConfig> {

    private final HashSet<Material> instaMineBlocks;

    public InstaMine() {
        super(TTPack.INSTA_MINE, Material.DEEPSLATE);
        instaMineBlocks = new HashSet<>();
        for (String block : config().blocks()) {
            Material item = Material.matchMaterial(block);
            if (item != null && item.isBlock()) {
                instaMineBlocks.add(item);
            }
        }
    }

    @EventHandler
    public void onBeginBreak(BlockDamageEvent e) {
        if (!Permission.INSTA_MINE.check(e.getPlayer())) return;
        Player player = e.getPlayer();
        ItemStack item = e.getItemInHand();
        Block block = e.getBlock();
        if (!instaMineBlocks.contains(block.getType())) return;

        if (item.getType().equals(Material.NETHERITE_PICKAXE) && hasHasteTwo(player) && isEfficiencyFive(item)) {
            e.setInstaBreak(true);
            player.playSound(block.getLocation(), block.getBlockData().getSoundGroup().getBreakSound(), 1f, 1f);
        }
    }

    private boolean hasHasteTwo(Player player) {
        PotionEffect potion = player.getPotionEffect(PotionEffectType.HASTE);
        if (potion == null) return false;
        return potion.getAmplifier() >= 1;
    }

    private boolean isEfficiencyFive(ItemStack item) {
        return item.getItemMeta().getEnchantLevel(Enchantment.EFFICIENCY) >= 5;
    }
}
