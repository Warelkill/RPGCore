package fr.rpgcore.Database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import fr.rpgcore.Main;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {

    private HikariDataSource dataSource;

    public DatabaseManager() { // Rebuild thanks to GEMINI
        String host = Main.getInstance().getConfig().getString("database.url");
        String database = Main.getInstance().getConfig().getString("database.table_name");
        String username = Main.getInstance().getConfig().getString("database.username");
        String password = Main.getInstance().getConfig().getString("database.password");

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://" + host + "/" + database);
        config.setUsername(username);
        config.setPassword(password);

        // Optimized settings for HikariCP
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        config.addDataSourceProperty("useServerPrepStmts", "true");

        // Maximum number of connections in the pool
        config.setMaximumPoolSize(10);
        
        // Timeout
        config.setConnectionTimeout(5000); 

        try {
            dataSource = new HikariDataSource(config);
            initTables();
            Main.getInstance().getLogger().info("Successfully connected to the database with HikariCP!");
        } catch (Exception e) {
            Main.getInstance().getLogger().severe("Could not connect to the database! Check your configuration: " + e.getMessage());
        }
    }

    private void initTables() {
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {

            // Create players' statistics table.
            String players_level_sql = "CREATE TABLE IF NOT EXISTS players_stats (" +
                    "uuid VARCHAR(36) PRIMARY KEY, " +
                    "level INTEGER, " +
                    "strengthPoints INTEGER, " +
                    "intelligencePoints INTEGER, " +
                    "vitalityPoints INTEGER, " +
                    "agilityPoints INTEGER, " +
                    "dexterityPoint INTEGER)";
            statement.execute(players_level_sql);

        } catch (SQLException e) {
            Main.getInstance().getLogger().severe("Could not initialize database tables: " + e.getMessage());
        }
    }

    public Connection getConnection() throws SQLException {
        if (dataSource == null) {
            throw new SQLException("DataSource is not initialized");
        }
        return dataSource.getConnection();
    }

    public void close() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }
}