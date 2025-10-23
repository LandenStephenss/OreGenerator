package com.olykir.oregenerator;

import org.bukkit.plugin.java.JavaPlugin;

public class OreGenerator extends JavaPlugin {

    private static OreManager oreManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        oreManager = new OreManager(this);
        getServer().getPluginManager().registerEvents(new OreListener(), this);
        getLogger().info("✅ OreGenerator enabled successfully!");
    }

    @Override
    public void onDisable() {
        getLogger().info("❌ OreGenerator disabled!");
    }

    public static OreManager getOreManager() {
        return oreManager;
    }
}
