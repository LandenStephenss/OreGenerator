package com.olykir.oregenerator;

import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.*;

public class OreManager {

    private final Map<Material, Double> oreChances = new HashMap<>();

    public OreManager(OreGenerator plugin) {
        FileConfiguration config = plugin.getConfig();

        if (config.getConfigurationSection("ores") == null) {
            plugin.getLogger().warning("⚠️ No 'ores' section found in config.yml!");
            return;
        }

        for (String key : config.getConfigurationSection("ores").getKeys(false)) {
            Material material = Material.matchMaterial(key.toUpperCase());
            if (material != null) {
                oreChances.put(material, config.getDouble("ores." + key));
            } else {
                plugin.getLogger().warning("Unknown material in config: " + key);
            }
        }
    }

    public Material getRandomOre() {
        if (oreChances.isEmpty())
            return Material.COBBLESTONE;

        double totalWeight = oreChances.values().stream().mapToDouble(Double::doubleValue).sum();
        double random = Math.random() * totalWeight;
        double cumulative = 0;

        for (Map.Entry<Material, Double> entry : oreChances.entrySet()) {
            cumulative += entry.getValue();
            if (random <= cumulative) {
                return entry.getKey();
            }
        }

        return Material.COBBLESTONE; // fallback
    }
}
