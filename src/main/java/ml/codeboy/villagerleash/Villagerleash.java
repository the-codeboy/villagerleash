package ml.codeboy.villagerleash;

import ml.codeboy.bukkitbootstrap.config.ConfigReader;
import ml.codeboy.bukkitbootstrap.config.ConfigScope;
import ml.codeboy.bukkitbootstrap.config.Configurable;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Arrays;
import java.util.List;

@Configurable(
        name = "config.yml",
        scope = ConfigScope.PRIVATE,
        comments = "If useWhiteList is true only entities on the whitelist can be leashed.\nIf useBlackList those on the blacklist can not be leashed"
)
public final class Villagerleash extends JavaPlugin implements Listener {
    private static boolean useWhiteList = false;
    private static boolean useBlackList = false;
    private static List<String> whiteList = Arrays.asList("VILLAGER");
    private static List<String> blackList = Arrays.asList("CREEPER");

    public void onEnable() {
        this.getServer().getPluginManager().registerEvents(this, this);
        ConfigReader.readConfig(this.getClass());
    }

    @EventHandler
    private void onLeash(PlayerInteractAtEntityEvent event) {
        Entity entity = event.getRightClicked();
        if (entity instanceof LivingEntity) {
            Player player = event.getPlayer();
            LivingEntity le = (LivingEntity) entity;
            if (le.isLeashed()) {
                if (player.equals(le.getLeashHolder())) {
                    le.setLeashHolder(null);
                    le.getWorld().dropItemNaturally(le.getLocation(), new ItemStack(Material.LEAD));
                }
            } else {
                if (!this.mayLeash(player, entity)) {
                    return;
                }

                ItemStack item = player.getInventory().getItemInMainHand();
                ItemStack item2 = player.getInventory().getItemInOffHand();
                if (item != null && item.getType() == Material.LEAD) {
                    this.leash(player, le, item);
                } else if (item2 != null && item2.getType() == Material.LEAD) {
                    this.leash(player, le, item2);
                }
            }
        }
    }

    private boolean mayLeash(Player player, Entity entity) {
        String entityName = entity.getType().name();
        return (!useWhiteList || whiteList.contains(entityName)) && (!useBlackList || !blackList.contains(entityName))
               && player.hasPermission("leash.use");
    }

    private void leash(final Player player, final LivingEntity entity, final ItemStack leash) {
        (new BukkitRunnable() {
            public void run() {
                entity.setLeashHolder(player);
                if (player.getGameMode() != GameMode.CREATIVE) {
                    leash.setAmount(leash.getAmount() - 1);
                }
            }
        }).runTask(this);
    }

    public void onDisable() {
    }
}