package fr.rpgcore.Entity;

import fr.rpgcore.Combat.HealthBarManager;
import fr.rpgcore.Combat.HealthComponent;
import fr.rpgcore.Main;
import fr.rpgcore.Statistics.Stats;
import org.bukkit.entity.Entity;

import java.util.UUID;

public abstract class RPGEntity {
    private UUID uuid;
    private Entity entity;
    private Stats stats;
    private int level;
    private HealthComponent healthComponent;

    public RPGEntity(Entity entity, Stats stats, int level) {
        this.uuid = entity.getUniqueId();
        this.entity = entity;
        this.stats = stats;
        this.level = level;
        this.healthComponent = new HealthComponent(stats.getHealth(), stats.getDefense());
    }

    public void kill() {
        entity.remove();
        HealthBarManager hbm = Main.getHealthBarManager();

        hbm.removeHealthBar(entity);
    }

    public boolean checkDeath() {
        return healthComponent.getHealth() <= 0;
    }

    public void damage(double amount) {
        healthComponent.damage(amount);

        HealthBarManager hbm = Main.getHealthBarManager();
        hbm.displayDamage(entity, amount);
        hbm.updateHealthBar(entity);
        checkDeath();
    }

    public void heal(double amount) {
        healthComponent.heal(amount);

        HealthBarManager hbm = Main.getHealthBarManager();
        hbm.updateHealthBar(entity);
    }

    public UUID getUniqueID() {
        return uuid;
    }

    public Entity getEntity() {
        return entity;
    }

    public Stats getStats() {
        return stats;
    }

    public int getLevel() {
        return level;
    }

    public HealthComponent getHealthComponent() {
        return healthComponent;
    }
}
