package fr.rpgcore.Combat;

import fr.rpgcore.Entity.EntityManager;
import fr.rpgcore.Entity.RPGEntity;
import fr.rpgcore.Main;
import fr.rpgcore.Statistics.StatsManager;
import io.papermc.paper.event.player.PrePlayerAttackEntityEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class CombatListener implements Listener {

    @EventHandler
    public void onPlayerAttack(PrePlayerAttackEntityEvent e) {
        Entity attacked_entity = e.getAttacked();
        Player p = e.getPlayer();
        StatsManager statsm = Main.getStatsManager();
        EntityManager entitym = Main.getEntityManager();
        HealthBarManager hbm = Main.getHealthBarManager();

        RPGEntity rpgEntity = entitym.getRPGEntity(attacked_entity);
        
        if (rpgEntity != null) {
            double damage = statsm.getHitDamage(p);

            Bukkit.getLogger().info(String.valueOf(damage));
            rpgEntity.damage(damage);
            if (rpgEntity.checkDeath()) {
                rpgEntity.kill();
                hbm.removeHealthBar(attacked_entity);
            }
        }

        e.setCancelled(true);
    }
}