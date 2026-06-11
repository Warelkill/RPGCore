package fr.rpgcore.Entity;

import fr.rpgcore.Entity.entities.BasicEntity;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class EntityManager {

    private final Map<UUID, RPGEntity> entities = new HashMap<>();

    public RPGEntity getRPGEntity(Entity entity) {
        if (!entities.containsKey(entity.getUniqueId())) {
            RPGEntity rpgEntity = new BasicEntity(entity);
            entities.put(entity.getUniqueId(), rpgEntity);
            return rpgEntity;
        }
        return entities.get(entity.getUniqueId());
    }

    public void setRPGEntity(Entity entity, RPGEntity rpgEntity) {
        entities.put(entity.getUniqueId(), rpgEntity);
    }

    public void removeRPGEntity(Entity entity) {
        entities.remove(entity.getUniqueId());
    }
}