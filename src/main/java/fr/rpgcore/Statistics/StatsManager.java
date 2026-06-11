package fr.rpgcore.Statistics;


import fr.rpgcore.Items.ItemsManager;
import fr.rpgcore.Main;
import fr.rpgcore.Player.PlayerData;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class StatsManager {


    private final Map<UUID, Stats> playerStats = new HashMap<>();


    public StatsManager() {

    }

    public void recalculate(Player p) {
        PlayerData data = Main.getPlayerManager().getPlayerData(p);

        Stats stats = Stats.merge(data.toBasePlayerStats(), getEquipmentsStats(p));
        set(p, stats);

        double ratio_health = p.getHealth() / p.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();
        double maxHealth = stats.getHealth();
        double health = maxHealth * ratio_health;

        p.getAttribute(Attribute.GENERIC_MAX_HEALTH).setBaseValue(maxHealth);
        p.setHealth(health);
    }


    public Stats getEquipmentsStats(Player p) {
        ItemsManager itemsm = Main.getItemsManager();
        Stats helmetStats = itemsm.get(p.getInventory().getHelmet()).getItemStats();
        Stats chestplateStats = itemsm.get(p.getInventory().getChestplate()).getItemStats();
        Stats leggingsStats = itemsm.get(p.getInventory().getLeggings()).getItemStats();
        Stats bootsStats = itemsm.get(p.getInventory().getBoots()).getItemStats();
        Stats firstHandStats = itemsm.get(p.getInventory().getItemInMainHand()).getItemStats();
        Stats secondHandStats = itemsm.get(p.getInventory().getItemInOffHand()).getItemStats();

        return Stats.merge(helmetStats, chestplateStats, leggingsStats, bootsStats, firstHandStats, secondHandStats);
    }

    public double getDamageWithCurrentEquipment(Player p) {
        Stats player_stats = get(p);
        return player_stats.getBase_damage() * (player_stats.getStrength()/100);
    }

    public double getHitDamage(Player p) {
        double damage = getDamageWithCurrentEquipment(p);
        Stats player_stats = get(p);
        double roll = Math.random();
        if(roll <= (player_stats.getCritChance()/100)) {
            damage *= (player_stats.getCritDamage()/100 + 1);
        }

        return damage;
    }

    public Stats get(Player p) {
        return playerStats.get(p.getUniqueId());
    }
    public Stats get(UUID uuid) {
        return playerStats.get(uuid);
    }

    public void set(Player p, Stats stats) {
        playerStats.put(p.getUniqueId(), stats);
    }

    public void set(UUID uuid, Stats stats) {
        playerStats.put(uuid, stats);
    }

}
