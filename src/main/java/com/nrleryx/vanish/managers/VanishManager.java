package com.nrleryx.vanish.managers;

import com.nrleryx.vanish.VanishPlugin;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class VanishManager {

    private final VanishPlugin plugin;
    private final Set<UUID> vanishedPlayers;

    public VanishManager(VanishPlugin plugin) {
        this.plugin = plugin;
        this.vanishedPlayers = new HashSet<>();
    }

    public void vanish(Player player) {
        if (isVanished(player)) {
            return;
        }

        vanishedPlayers.add(player.getUniqueId());

        for (Player online : Bukkit.getOnlinePlayers()) {
            if (!online.hasPermission("vanish.see")) {
                online.hidePlayer(plugin, player);
            }
        }

        player.setInvisible(true);
        player.setCollidable(false);
        
        if (plugin.getConfig().getBoolean("actionbar.enabled", true)) {
            sendActionBar(player, plugin.getConfig().getString("actionbar.message", "&7You are vanished"));
        }

        if (plugin.getConfig().getBoolean("tab-hide", true)) {
            player.setPlayerListName("");
        }

        player.sendMessage(ChatColor.translateAlternateColorCodes('&', 
            plugin.getConfig().getString("messages.vanished", "&7You are now vanished")));
    }

    public void unvanish(Player player) {
        if (!isVanished(player)) {
            return;
        }

        vanishedPlayers.remove(player.getUniqueId());

        for (Player online : Bukkit.getOnlinePlayers()) {
            online.showPlayer(plugin, player);
        }

        player.setInvisible(false);
        player.setCollidable(true);
        player.removePotionEffect(PotionEffectType.INVISIBILITY);

        if (plugin.getConfig().getBoolean("tab-hide", true)) {
            player.setPlayerListName(null);
        }

        player.sendMessage(ChatColor.translateAlternateColorCodes('&', 
            plugin.getConfig().getString("messages.unvanished", "&7You are no longer vanished")));
    }

    public boolean isVanished(Player player) {
        return vanishedPlayers.contains(player.getUniqueId());
    }

    public void unvanishAll() {
        for (UUID uuid : new HashSet<>(vanishedPlayers)) {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null) {
                unvanish(player);
            }
        }
        vanishedPlayers.clear();
    }

    public void updateVisibility(Player player) {
        if (isVanished(player)) {
            for (Player online : Bukkit.getOnlinePlayers()) {
                if (!online.hasPermission("vanish.see")) {
                    online.hidePlayer(plugin, player);
                } else {
                    online.showPlayer(plugin, player);
                }
            }
        }
    }

    private void sendActionBar(Player player, String message) {
        String colored = ChatColor.translateAlternateColorCodes('&', message);
        try {
            player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                net.md_5.bungee.api.chat.TextComponent.fromLegacyText(colored));
        } catch (Exception e) {
            player.sendMessage(colored);
        }
    }
}

