package com.nrleryx.vanish;

import com.nrleryx.vanish.commands.VanishCommand;
import com.nrleryx.vanish.listeners.VanishListener;
import com.nrleryx.vanish.managers.VanishManager;
import org.bukkit.plugin.java.JavaPlugin;

public class VanishPlugin extends JavaPlugin {

    private static VanishPlugin instance;
    private VanishManager vanishManager;

    @Override
    public void onEnable() {
        instance = this;
        
        saveDefaultConfig();
        
        vanishManager = new VanishManager(this);
        
        getCommand("vanish").setExecutor(new VanishCommand(this));
        getCommand("v").setExecutor(new VanishCommand(this));
        
        getServer().getPluginManager().registerEvents(new VanishListener(this), this);
        
        getLogger().info("VanishPlugin has been enabled!");
    }

    @Override
    public void onDisable() {
        vanishManager.unvanishAll();
        getLogger().info("VanishPlugin has been disabled!");
    }

    public static VanishPlugin getInstance() {
        return instance;
    }

    public VanishManager getVanishManager() {
        return vanishManager;
    }
}

