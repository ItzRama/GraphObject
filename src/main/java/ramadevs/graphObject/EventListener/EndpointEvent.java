package ramadevs.graphObject.EventListener;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import ramadevs.graphObject.GraphObject;

public class EndpointEvent implements Listener {
    public GraphObject plugin;
    public EndpointEvent(GraphObject plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBlockBreakEvent(BlockBreakEvent e) {
//        plugin.getServer().broadcast(e.getBlock().toString(), "SRV");
//        plugin.getServer().broadcastMessage("Block Dihancurkan: " + e.getBlock().getType().name());
        Player p = e.getPlayer();

        if (p.getInventory().getItemInMainHand().getType() == Material.STICK) {
            plugin.startBlock = e.getBlock();
        } else if (p.getInventory().getItemInMainHand().getType() == Material.BLAZE_ROD) {
            plugin.endBlock = e.getBlock();
        }

    }


}
