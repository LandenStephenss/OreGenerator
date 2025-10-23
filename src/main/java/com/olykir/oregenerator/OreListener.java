package com.olykir.oregenerator;

import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockFormEvent;

public class OreListener implements Listener {

    @EventHandler
    public void onBlockForm(BlockFormEvent event) {
        Material newType = event.getNewState().getType();

        // Only modify when lava + water creates cobblestone/stone
        if (newType == Material.COBBLESTONE || newType == Material.STONE) {
            Material ore = OreGenerator.getOreManager().getRandomOre();
            event.getNewState().setType(ore);
        }
    }
}
