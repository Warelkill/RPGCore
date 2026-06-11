package fr.rpgcore.Combat;

import fr.rpgcore.Entity.RPGEntity;
import fr.rpgcore.Main;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.TextDisplay;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Transformation;
import org.joml.Vector3f;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class HealthBarManager {

    private final Map<UUID, TextDisplay> healthBarTextDisplays = new HashMap<>();
    private final MiniMessage miniMessage = MiniMessage.miniMessage();
    private final DecimalFormat decimalFormat = new DecimalFormat("#.##");

    public TextDisplay getTextDisplay(Entity entity) {
        return healthBarTextDisplays.get(entity.getUniqueId());
    }

    public void setTextDisplay(Entity entity, TextDisplay tDisplay) {
        healthBarTextDisplays.put(entity.getUniqueId(), tDisplay);
    }

    public void createHealthBar(Entity entity) {
        if (healthBarTextDisplays.containsKey(entity.getUniqueId())) {
            return;
        }

        RPGEntity rpgEntity = Main.getEntityManager().getRPGEntity(entity);
        if (rpgEntity == null) {
            return;
        }

        Location spawnLoc = entity.getLocation().add(0, entity.getHeight() + 0.5, 0);
        TextDisplay tDisplay = entity.getWorld().spawn(spawnLoc, TextDisplay.class);
        
        tDisplay.setBillboard(Display.Billboard.CENTER);
        tDisplay.setShadowed(true);
        tDisplay.setPersistent(false);

        healthBarTextDisplays.put(entity.getUniqueId(), tDisplay);
        updateHealthBar(entity);
    }

    public void updateHealthBar(Entity entity) {
        RPGEntity rpgEntity = Main.getEntityManager().getRPGEntity(entity);
        TextDisplay tDisplay = getTextDisplay(entity);

        if (rpgEntity != null && tDisplay == null && entity.isValid()) {
            createHealthBar(entity);
            tDisplay = getTextDisplay(entity);
        }

        if (rpgEntity == null || tDisplay == null || !entity.isValid()) {
            removeHealthBar(entity);
            return;
        }

        HealthComponent hc = rpgEntity.getHealthComponent();
        double currentHealth = hc.getHealth();
        double maxHealth = hc.getMaxHealth();

        double healthPercentage = currentHealth / maxHealth;
        String color = healthPercentage > 0.6 ? "<green>" : (healthPercentage > 0.3 ? "<yellow>" : "<red>");

        Component healthText = miniMessage.deserialize(color + decimalFormat.format(currentHealth) + "/" + decimalFormat.format(maxHealth) + " HP");
        tDisplay.text(healthText);

        tDisplay.teleport(entity.getLocation().add(0, entity.getHeight() + 0.5, 0));
    }

    public void removeHealthBar(Entity entity) {
        TextDisplay tDisplay = healthBarTextDisplays.remove(entity.getUniqueId());
        if (tDisplay != null) {
            tDisplay.remove();
        }
    }

    public void displayDamage(Entity entity, double damageAmount) {
        Location spawnLoc = entity.getLocation().add(0, entity.getHeight() + 1.0, 0); // Above HealthBar

        TextDisplay damageDisplay = entity.getWorld().spawn(spawnLoc, TextDisplay.class);
        damageDisplay.text(miniMessage.deserialize("<red>-" + decimalFormat.format(damageAmount)));
        damageDisplay.setBillboard(Display.Billboard.CENTER);
        damageDisplay.setShadowed(true);
        damageDisplay.setBrightness(new Display.Brightness(15, 15));
        damageDisplay.setPersistent(false);

        // Let it float a bit over than fade up
        Transformation transformation = damageDisplay.getTransformation();
        transformation.getTranslation().add(new Vector3f(0, 0.5f, 0));
        damageDisplay.setTransformation(transformation);

        // Wait 1.5 seconds before removing the display
        new BukkitRunnable() {
            private int ticks = 0;
            private final int duration = 30; // 1.5 seconds (30 ticks)

            @Override
            public void run() {
                if (!damageDisplay.isValid() || ticks >= duration) {
                    damageDisplay.remove();
                    cancel();
                    return;
                }
                ticks++;
            }
        }.runTaskTimer(Main.getInstance(), 0L, 1L);
    }
}