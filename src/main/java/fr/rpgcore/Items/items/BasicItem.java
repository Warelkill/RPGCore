package fr.rpgcore.Items.items;

import fr.rpgcore.Items.CustomItems;
import fr.rpgcore.Items.Enchantments;
import fr.rpgcore.Statistics.Stats;
import net.kyori.adventure.text.event.ClickEvent;
import org.bukkit.inventory.ItemStack;

import javax.annotation.Nullable;


public class BasicItem extends CustomItems {

    public BasicItem(@Nullable ItemStack it) {
        super(Stats.ZERO(), it);
    }

    @Override
    public void handleClick(ClickEvent e) {
    }

    @Override
    public Stats getItemStats() {
        return Stats.merge(basicStats, Enchantments.getEnchantmentStats(this.baseItem));
    }
}
