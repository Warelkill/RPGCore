package fr.rpgcore.Player;

import fr.rpgcore.Database.DatabaseManager;
import fr.rpgcore.Main;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerManager {

    private final Map<UUID, PlayerData> playerData = new HashMap<>();

    public PlayerData getPlayerData(UUID uuid) {
        return playerData.getOrDefault(uuid, PlayerData.ZERO());
    }

    public PlayerData getPlayerData(Player p) {
        return playerData.getOrDefault(p.getUniqueId(), PlayerData.ZERO());
    }

    public void setPlayerData(UUID uuid, PlayerData playerD) {
        playerData.put(uuid, playerD);
    }

    public void setPlayerData(Player p, PlayerData playerD) {
        playerData.put(p.getUniqueId(), playerD);
    }

    public void PlayerJoined(Player p) {
        // Load data asynchronously to avoid freezing the server
        Bukkit.getScheduler().runTaskAsynchronously(Main.getInstance(), () -> {
            try {
                PlayerData playerD = getPlayerDataFromDataBase(p);
                // Back to main thread to update the map and potentially trigger other things
                Bukkit.getScheduler().runTask(Main.getInstance(), () -> setPlayerData(p, playerD));
            } catch (SQLException e) {
                PlayerData playerD = PlayerData.BASE();
                Bukkit.getScheduler().runTask(Main.getInstance(), () -> {
                    setPlayerData(p, playerD);
                    MiniMessage mm = MiniMessage.miniMessage();
                    Component message_component = mm.deserialize("<dark_red>An error occurred while retrieving your Data, so you will have the basic one for the moment !</dark_red>");
                    p.sendMessage(message_component);
                });
                Bukkit.getLogger().severe("Error loading data for " + p.getName() + ": " + e.getMessage());
            }
        });
    }

    public void PlayerLeft(Player p) {
        savePlayerDataInDataBase(p);
        playerData.remove(p.getUniqueId());
    }

    public void savePlayerDataInDataBase(Player p) {
        Bukkit.getScheduler().runTaskAsynchronously(Main.getInstance(), () -> {
            try {
                sendPlayerDataFromDataBase(p);
            } catch (SQLException e) {
                Bukkit.getLogger().severe("Error saving data for " + p.getName() + ": " + e.getMessage());
            }
        });
    }

    public PlayerData getPlayerDataFromDataBase(Player p) throws SQLException {
        DatabaseManager dbm = Main.getDatabaseManager();
        String request = "SELECT level, strengthPoints, intelligencePoints, vitalityPoints, agilityPoints, dexterityPoint FROM players_stats WHERE uuid = ?";
        
        try (Connection conn = dbm.getConnection();
             PreparedStatement preparedstatement = conn.prepareStatement(request)) {
            
            preparedstatement.setString(1, p.getUniqueId().toString());

            try (ResultSet rs = preparedstatement.executeQuery()) {
                if (rs.next()) {
                    int level = rs.getInt("level");
                    int strengthPoints = rs.getInt("strengthPoints");
                    int intelligencePoints = rs.getInt("intelligencePoints");
                    int vitalityPoints = rs.getInt("vitalityPoints");
                    int agilityPoints = rs.getInt("agilityPoints");
                    int dexterityPoint = rs.getInt("dexterityPoint");
                    return new PlayerData(level, strengthPoints, intelligencePoints, vitalityPoints, agilityPoints, dexterityPoint);
                } else {
                    return PlayerData.ZERO();
                }
            }
        }
    }

    public void sendPlayerDataFromDataBase(Player p) throws SQLException {
        String request = "INSERT INTO players_stats (uuid, level, strengthPoints, intelligencePoints, vitalityPoints, agilityPoints, dexterityPoint) VALUES (?, ?, ?, ?, ?, ?, ?)" +
                " ON DUPLICATE KEY UPDATE level = VALUES(level)," +
                " strengthPoints = VALUES(strengthPoints)," +
                " intelligencePoints = VALUES(intelligencePoints)," +
                " vitalityPoints = VALUES(vitalityPoints)," +
                " agilityPoints = VALUES(agilityPoints)," +
                " dexterityPoint = VALUES(dexterityPoint);";

        PlayerData playerD = getPlayerData(p);
        DatabaseManager dbm = Main.getDatabaseManager();

        try (Connection conn = dbm.getConnection();
             PreparedStatement preparedstatement = conn.prepareStatement(request)) {

            preparedstatement.setString(1, p.getUniqueId().toString());
            preparedstatement.setInt(2, playerD.getLevel());
            preparedstatement.setInt(3, playerD.getStrengthPoints());
            preparedstatement.setInt(4, playerD.getIntelligencePoints());
            preparedstatement.setInt(5, playerD.getVitalityPoints());
            preparedstatement.setInt(6, playerD.getAgilityPoints());
            preparedstatement.setInt(7, playerD.getDexterityPoint());

            preparedstatement.executeUpdate();
        }
    }

}