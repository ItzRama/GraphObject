package ramadevs.graphObject;

import org.bukkit.block.Block;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import ramadevs.graphObject.Command.CommandManager;
import ramadevs.graphObject.EventListener.EndpointEvent;

public final class GraphObject extends JavaPlugin {

    public Block startBlock, endBlock;

    @Override
    public void onEnable() {
        // Plugin startup logic
        getServer().getPluginManager().registerEvents(new EndpointEvent(this), this);
        getCommand("start").setExecutor(new CommandManager(this));
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
