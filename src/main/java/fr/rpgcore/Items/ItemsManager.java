package fr.rpgcore.Items;

import fr.rpgcore.Items.items.BasicItem;
import fr.rpgcore.Main;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ItemsManager {
    private final Map<UUID, CustomItems> customItems = new HashMap<>();
    private final CustomItems defaultCustomItem = new BasicItem(new ItemStack(Material.STICK));

    public CustomItems get(UUID uuid) {
        return customItems.getOrDefault(uuid, defaultCustomItem);
    }

    public CustomItems get(ItemStack it) {
        if (it == null) {return new BasicItem(null);}
        if (it.getItemMeta() == null) {return new BasicItem(it);}
        String uuid = it.getItemMeta().getPersistentDataContainer().get(Main.getInstance().getUUIDKey(), PersistentDataType.STRING);
        if (uuid == null) {return new BasicItem(it);}
        return customItems.getOrDefault(UUID.fromString(uuid), new BasicItem(it));
    }

}
