package com.nrleryx.vanish.listeners;

import com.nrleryx.vanish.VanishPlugin;
import com.nrleryx.vanish.managers.VanishManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class VanishListener implements Listener {

    private final VanishPlugin plugin;
    private final VanishManager vanishManager;

    public VanishListener(VanishPlugin plugin) {
        this.plugin = plugin;
        this.vanishManager = plugin.getVanishManager();
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        
        for (Player vanished : plugin.getServer().getOnlinePlayers()) {
            if (vanishManager.isVanished(vanished)) {
                if (!player.hasPermission("vanish.see")) {
                    player.hidePlayer(plugin, vanished);
                }
            }
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        if (vanishManager.isVanished(player)) {
            vanishManager.unvanish(player);
        }
    }

    @EventHandler
    public void onEntityDamage(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player) {
            Player attacker = (Player) event.getDamager();
            if (vanishManager.isVanished(attacker) && !plugin.getConfig().getBoolean("allow-damage", false)) {
                event.setCancelled(true);
            }
        }

        if (event.getEntity() instanceof Player) {
            Player victim = (Player) event.getEntity();
            if (vanishManager.isVanished(victim) && !plugin.getConfig().getBoolean("allow-damage", false)) {
                event.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onEntityTarget(EntityTargetEvent event) {
        if (event.getTarget() instanceof Player) {
            Player target = (Player) event.getTarget();
            if (vanishManager.isVanished(target)) {
                event.setCancelled(true);
            }
        }
    }
}

