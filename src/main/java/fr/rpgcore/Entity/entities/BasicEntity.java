package fr.rpgcore.Entity.entities;

import fr.rpgcore.Entity.RPGEntity;
import fr.rpgcore.Statistics.Stats;
import org.bukkit.entity.Entity;


public class BasicEntity extends RPGEntity {
    public BasicEntity(Entity entity) {
        super(entity, Stats.ZERO(), 0);
    }
}
