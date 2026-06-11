package fr.rpgcore;

import fr.rpgcore.Combat.CombatListener;
import fr.rpgcore.Combat.HealthBarManager;
import fr.rpgcore.Database.DatabaseManager;
import fr.rpgcore.Entity.EntityListener;
import fr.rpgcore.Entity.EntityManager;
import fr.rpgcore.Items.ItemsManager;
import fr.rpgcore.Player.PlayerManager;
import fr.rpgcore.Statistics.StatsListeners;
import fr.rpgcore.Statistics.StatsManager;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

public final class Main extends JavaPlugin {

    private static Main instance;
    private static DatabaseManager dbm;
    private static StatsManager statsm;
    private static ItemsManager itemsm;
    private static PlayerManager playerm;
    private static EntityManager entitym;
    private static HealthBarManager healtbarm;

    private final NamespacedKey uuidKey = new NamespacedKey(this, "UUID");

    @Override
    public void onEnable() {
        instance = this;
        initDatabase();
        initStatsSystem();
        initItemsManager();
        initPlayerManager();
        initEntityManager();
        initHealthBarManager();

        saveDefaultConfig();

        if (Bukkit.getPluginCommand("test") != null) {
            Bukkit.getPluginCommand("test").setExecutor(new Test());
        }

        PluginManager pm = Bukkit.getPluginManager();
        pm.registerEvents(new StatsListeners(), this);
        pm.registerEvents(new CombatListener(), this);
        pm.registerEvents(new EntityListener(), this);

        new BukkitRunnable() {
            @Override
            public void run() {
                saveToDatabase();
            }
        }.runTaskTimer(this, 0L, 20*180);
    }

    public NamespacedKey getUUIDKey() {
        return uuidKey;
    }

    private void initDatabase() {
        dbm = new DatabaseManager();
    }

    private void initStatsSystem() {
        statsm = new StatsManager();
    }

    private void initItemsManager() {
        itemsm = new ItemsManager();
    }

    private void initPlayerManager() {
        playerm = new PlayerManager();
    }

    private void initEntityManager() {
        entitym = new EntityManager();
    }
    private void initHealthBarManager() {
        healtbarm = new HealthBarManager();
    }

    public static Main getInstance() {
        return instance;
    }
    public static DatabaseManager getDatabaseManager() {
        return dbm;
    }

    public static StatsManager getStatsManager() {
        return statsm;
    }

    public static ItemsManager getItemsManager() {
        return itemsm;
    }

    public static PlayerManager getPlayerManager() {
        return playerm;
    }
    public static EntityManager getEntityManager() {
        return entitym;
    }
    public static HealthBarManager getHealthBarManager() {
        return healtbarm;
    }

    private void saveToDatabase() {
        for(Player p : Bukkit.getOnlinePlayers()) {
            playerm.savePlayerDataInDataBase(p);
        }
        Bukkit.getLogger().info("Saved to Database");
    }

    @Override
    public void onDisable() {
        saveToDatabase();
        if (dbm != null) {
            dbm.close();
        }
    }
}