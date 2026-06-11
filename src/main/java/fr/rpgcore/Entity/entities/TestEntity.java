package fr.rpgcore.Entity.entities;

import fr.rpgcore.Entity.RPGEntity;
import fr.rpgcore.Statistics.Stats;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public class TestEntity extends RPGEntity {
    public TestEntity(Entity entity) {
        super(entity, new Stats(40, 1, 1, 1 ,1, 1, 1, 100), 1);
    }
}
