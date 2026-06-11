package fr.rpgcore.Entity;

import fr.rpgcore.Main;
import org.bukkit.entity.Entity;
import org.bukkit.entity.TextDisplay;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.world.ChunkUnloadEvent;

public class EntityListener implements Listener {

    @EventHandler
    public void onEntitySpawn(EntitySpawnEvent event) {
        Entity entity = event.getEntity();
        if (!(entity instanceof org.bukkit.entity.Player) && !(entity instanceof TextDisplay)) {
            Main.getHealthBarManager().createHealthBar(entity);
        }
    }

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        Entity entity = event.getEntity();
        Main.getHealthBarManager().removeHealthBar(entity);
        Main.getEntityManager().removeRPGEntity(entity);
    }

    @EventHandler
    public void onChunkUnload(ChunkUnloadEvent event) {
        for (Entity entity : event.getChunk().getEntities()) {
            // Remove health bars for entities in unloading chunks to prevent ghost displays
            Main.getHealthBarManager().removeHealthBar(entity);
            // Optionally, remove RPGEntity from manager if you don't want to track despawned entities
            Main.getEntityManager().removeRPGEntity(entity);
        }
    }
}
