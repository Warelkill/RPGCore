package fr.rpgcore.Statistics;

import com.destroystokyo.paper.event.player.PlayerArmorChangeEvent;
import fr.rpgcore.Main;
import fr.rpgcore.Player.PlayerData;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class StatsListeners implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player p = e.getPlayer();
        Main.getPlayerManager().PlayerJoined(p);
        Main.getStatsManager().recalculate(p);
    }

    @EventHandler
    public void onArmorEquip(PlayerArmorChangeEvent e) {
        Main.getStatsManager().recalculate(e.getPlayer());
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent e) {
        Main.getStatsManager().recalculate((Player) e.getWhoClicked());
    }

    @EventHandler
    public void onHoldItemChange(PlayerItemHeldEvent e) {
        Main.getStatsManager().recalculate(e.getPlayer());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        Main.getPlayerManager().PlayerLeft(e.getPlayer());
    }
}
