package fr.rpgcore;

import fr.rpgcore.Entity.EntityManager;
import fr.rpgcore.Entity.RPGEntity;
import fr.rpgcore.Entity.entities.TestEntity;
import org.bukkit.entity.EntityType;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class Test implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if(!(commandSender instanceof Player)) {
            return false;
        }

        Player p = (Player) commandSender;

        Entity entity = p.getWorld().spawnEntity(p.getLocation(), EntityType.ZOMBIE);
        RPGEntity test_entity = new TestEntity(entity);
        EntityManager entitym = Main.getEntityManager();
        entitym.setRPGEntity(entity, test_entity);


        Bukkit.getLogger().info(entitym.getRPGEntity(entity).getStats().toString());
        return false;
    }
}
