package fr.rpgcore.Items;

import fr.rpgcore.Statistics.Stats;
import net.kyori.adventure.text.event.ClickEvent;
import org.bukkit.inventory.ItemStack;


public abstract class CustomItems {

    protected final Stats basicStats;
    protected final ItemStack baseItem;

    public CustomItems(Stats basicStats, ItemStack baseItem) {
        this.basicStats = basicStats;
        this.baseItem = baseItem;
    }

    public abstract void handleClick(ClickEvent e);
    public abstract Stats getItemStats();
    public Stats getBasicStats() {
        return basicStats;
    }
}
