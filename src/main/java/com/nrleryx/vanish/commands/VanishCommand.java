package com.nrleryx.vanish.commands;

import com.nrleryx.vanish.VanishPlugin;
import com.nrleryx.vanish.managers.VanishManager;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class VanishCommand implements CommandExecutor {

    private final VanishPlugin plugin;
    private final VanishManager vanishManager;

    public VanishCommand(VanishPlugin plugin) {
        this.plugin = plugin;
        this.vanishManager = plugin.getVanishManager();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Only players can use this command!");
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("vanish.use")) {
            player.sendMessage(ChatColor.RED + "You don't have permission to use this command!");
            return true;
        }

        if (args.length > 0 && player.hasPermission("vanish.others")) {
            Player target = plugin.getServer().getPlayer(args[0]);
            if (target == null) {
                player.sendMessage(ChatColor.RED + "Player not found!");
                return true;
            }

            if (vanishManager.isVanished(target)) {
                vanishManager.unvanish(target);
                player.sendMessage(ChatColor.GREEN + target.getName() + " is no longer vanished.");
            } else {
                vanishManager.vanish(target);
                player.sendMessage(ChatColor.GREEN + target.getName() + " is now vanished.");
            }
            return true;
        }

        if (vanishManager.isVanished(player)) {
            vanishManager.unvanish(player);
        } else {
            vanishManager.vanish(player);
        }

        return true;
    }
}

