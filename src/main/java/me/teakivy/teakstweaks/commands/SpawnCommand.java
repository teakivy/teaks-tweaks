package me.teakivy.teakstweaks.commands;

import me.teakivy.teakstweaks.packs.spawn.SpawnConfig;
import me.teakivy.teakstweaks.packs.ConfigurablePack;
import me.teakivy.teakstweaks.utils.register.TTPack;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import me.teakivy.teakstweaks.TeaksTweaks;
import me.teakivy.teakstweaks.packs.back.Back;
import me.teakivy.teakstweaks.utils.ErrorType;
import me.teakivy.teakstweaks.utils.command.AbstractCommand;
import me.teakivy.teakstweaks.utils.permission.Permission;
import me.teakivy.teakstweaks.utils.register.TTCommand;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Player;
import java.util.Objects;

public class SpawnCommand extends AbstractCommand {

    public SpawnCommand() {
        super(TTCommand.SPAWN, "spawn");

    }

    @Override
    public LiteralCommandNode<CommandSourceStack> getCommand() {
        return Commands.literal("spawn")
                .requires(perm(Permission.COMMAND_SPAWN))
                .executes(playerOnly(this::spawn))
                .build();

    }

    private int spawn(CommandContext<CommandSourceStack> context) {
        Player player = (Player) context.getSource().getSender();
        if (isOnCooldown(player)) {
            player.sendMessage(getError("on_cooldown", insert("time", getCooldownTime())));
            return Command.SINGLE_SUCCESS;
        }

        teleportToSpawn(player);
        setCooldown(player);
        return Command.SINGLE_SUCCESS;
    }

    private void teleportToSpawn(Player player) {
        World world = Bukkit.getWorld(Objects.requireNonNull(ConfigurablePack.config(SpawnConfig.class).world()));
        if (world == null) {
            player.sendMessage(ErrorType.UNKNOWN_ERROR.m());
            return;
        }
        int teleportDelay = ConfigurablePack.config(SpawnConfig.class).teleportDelay();

        if (teleportDelay <= 0) {
            Back.backLoc.put(player.getUniqueId(), player.getLocation());
            player.teleportAsync(world.getSpawnLocation());
            player.sendMessage(getText("teleporting"));
            return;
        }
        player.sendMessage(getText("teleporting_delayed", insert("time", teleportDelay)));
        int x = player.getLocation().getBlockX();
        int y = player.getLocation().getBlockY();
        int z = player.getLocation().getBlockZ();
        TTPack.SPAWN.getPack().runTaskLater(() -> {
            if (x != player.getLocation().getBlockX() || y != player.getLocation().getBlockY() || z != player.getLocation().getBlockZ()) {
                player.sendMessage(getError("teleport_moved"));
                resetCooldown(player);
                return;
            }
            Back.backLoc.put(player.getUniqueId(), player.getLocation());
            player.teleportAsync(world.getSpawnLocation());
            player.sendMessage(getText("teleporting"));
        }, teleportDelay * 20L);
    }
}
