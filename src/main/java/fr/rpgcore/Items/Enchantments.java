package fr.rpgcore.Items;

import fr.rpgcore.Statistics.Stats;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

import java.util.Map;


public class Enchantments {

    public static final class EnchantmentBonus {
        private final Stats stat;
        private final double amountPerLevel;

        public EnchantmentBonus(
                Stats stat,
                double amountPerLevel
        ) {
            this.stat = stat;
            this.amountPerLevel = amountPerLevel;
        }

        public Stats stat() {
            return stat;
        }

        public double amountPerLevel() {
            return amountPerLevel;
        }
    }

    private static final Map<Enchantment, EnchantmentBonus> ENCHANT_BONUSES = // MADE BY CHATGPT
            Map.ofEntries(

                    // DAMAGE
                    Map.entry(
                            Enchantment.SHARPNESS,
                            new EnchantmentBonus(Stats.BASE_DAMAGE(), 5)
                    ),

                    Map.entry(
                            Enchantment.SMITE,
                            new EnchantmentBonus(Stats.BASE_DAMAGE(), 4)
                    ),

                    Map.entry(
                            Enchantment.BANE_OF_ARTHROPODS,
                            new EnchantmentBonus(Stats.BASE_DAMAGE(), 4)
                    ),

                    Map.entry(
                            Enchantment.POWER,
                            new EnchantmentBonus(Stats.BASE_DAMAGE(), 4)
                    ),

                    // CRIT DAMAGE
                    Map.entry(
                            Enchantment.FIRE_ASPECT,
                            new EnchantmentBonus(Stats.CRIT_DAMAGE(), 3)
                    ),

                    Map.entry(
                            Enchantment.FLAME,
                            new EnchantmentBonus(Stats.CRIT_DAMAGE(), 4)
                    ),

                    // DEFENSE
                    Map.entry(
                            Enchantment.PROTECTION,
                            new EnchantmentBonus(Stats.HEALTH(), 1)
                    ),

                    Map.entry(
                            Enchantment.BLAST_PROTECTION,
                            new EnchantmentBonus(Stats.DEFENSE(), 3)
                    ),

                    Map.entry(
                            Enchantment.FIRE_PROTECTION,
                            new EnchantmentBonus(Stats.DEFENSE(), 3)
                    ),

                    Map.entry(
                            Enchantment.PROJECTILE_PROTECTION,
                            new EnchantmentBonus(Stats.DEFENSE(), 3)
                    ),

                    Map.entry(
                            Enchantment.BREACH,
                            new EnchantmentBonus(Stats.DEFENSE(), 2)
                    ),

                    // SPEED
                    Map.entry(
                            Enchantment.SOUL_SPEED,
                            new EnchantmentBonus(Stats.SPEED(), 2)
                    ),

                    Map.entry(
                            Enchantment.SWIFT_SNEAK,
                            new EnchantmentBonus(Stats.SPEED(), 2)
                    ),

                    // STRENGTH
                    Map.entry(
                            Enchantment.DENSITY,
                            new EnchantmentBonus(Stats.STRENGTH(), 3)
                    ),

                    Map.entry(
                            Enchantment.IMPALING,
                            new EnchantmentBonus(Stats.STRENGTH(), 4)
                    ),

                    Map.entry(
                            Enchantment.PIERCING,
                            new EnchantmentBonus(Stats.STRENGTH(), 2)
                    ),

                    // INTELLIGENCE

                    Map.entry(
                            Enchantment.CHANNELING,
                            new EnchantmentBonus(Stats.INTELLIGENCE(), 5)
                    )
            );

    public static Stats getEnchantmentStat(Enchantment enchant, int level) {
        if(!ENCHANT_BONUSES.containsKey(enchant)) {
            return Stats.ZERO();
        }

        EnchantmentBonus enchantmentBonus = ENCHANT_BONUSES.get(enchant);
        Stats stats = enchantmentBonus.stat.mul(enchantmentBonus.amountPerLevel * level);
        return stats;
    }

    public static Stats getEnchantmentStats(ItemStack it) {
        Stats item_stats = Stats.ZERO();
        if(it == null) {
            return item_stats;
        }
        for(Map.Entry<Enchantment, Integer> enchant : it.getEnchantments().entrySet()) {
            Stats enchant_stats = getEnchantmentStat(enchant.getKey(), enchant.getValue());
            item_stats.merge(enchant_stats);
        }
        return item_stats;
    }
}
