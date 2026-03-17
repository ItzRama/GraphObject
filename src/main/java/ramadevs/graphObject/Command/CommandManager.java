package ramadevs.graphObject.Command;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ramadevs.graphObject.Data_Structure.Pair;
import ramadevs.graphObject.GraphObject;

import java.util.*;

public class CommandManager implements CommandExecutor {

    public GraphObject plugin;

    public CommandManager(GraphObject plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (!(commandSender instanceof Player p)) return true;

        switch (command.getName().toLowerCase()) {

            case "start" -> {

                if (plugin.startBlock == null || plugin.endBlock == null) {
                    p.sendMessage("Endpoint is not set correctly.");
                    return true;
                }

                long delay = 0;



                int[] dx = {1,-1,0,0};
                int[] dz = {0,0,-1,1};

                World world = plugin.startBlock.getWorld();
                int yLevel = plugin.startBlock.getY();

                int startX = plugin.startBlock.getX();
                int startZ = plugin.startBlock.getZ();

                int finishX = plugin.endBlock.getX();
                int finishZ = plugin.endBlock.getZ();


                HashMap<Pair, Pair> Parent = new HashMap<>();
                Parent.put(new Pair(startX,startZ), null);

                Queue<Pair> q = new LinkedList<>();
                HashSet<Pair> visited = new HashSet<>();

                ArrayList<Location> changed = new ArrayList<>();

                q.add(new Pair(startX, startZ));

                boolean found = false;

                while (!q.isEmpty() && !found) {

                    Pair top = q.poll();

                    int x = (int) top.first;
                    int z = (int) top.second;

                    if (visited.contains(top)) continue;
                    visited.add(top);

//                    if (Math.abs(x - startX) > 50 || Math.abs(z - startZ) > 50) continue;

                    Block block = world.getBlockAt(x, yLevel, z);

                    if (block.getType() != Material.AIR) continue;

                    long currentDelay = delay;

                    changed.add(new Location(world, x, yLevel, z));
                    block.setType(Material.GREEN_GLAZED_TERRACOTTA);

//                    delay += 2;

                    if (x == finishX && z == finishZ) {
                        found = true;
                        break;
                    }

                    for (int i = 0; i < 4; i++) {
                        int nx = x + dx[i], nz = z + dz[i];
                        Pair next = new Pair(nx, nz);
                        if (!visited.contains(next) && !Parent.containsKey(next)) {
                            Parent.put(new Pair(nx,nz), top);
                            q.add(next);
                        }
                    }
                }

                long finalDelay = delay;

                Bukkit.getScheduler().runTaskLater(plugin, () -> {

                    for (Location loc : changed) {
                        world.getBlockAt(loc).setType(Material.AIR);
//                        changed.remove(loc);
                    }
                    changed.clear();
                }, finalDelay + 20);

                finalDelay+=20;
                Bukkit.getScheduler().runTaskLater(plugin, () -> {
                    Pair current = new Pair(finishX, finishZ);
                    if (!Parent.containsKey(current)) return;

                    while (current != null) {
                        Block loc = Bukkit.getWorld("world").getBlockAt(current.first, yLevel, current.second);
                        loc.setType(Material.BLUE_WOOL);
                        changed.add(loc.getLocation());
                        current = Parent.get(current);
                    }
                }, finalDelay+20);
                finalDelay+=20;

                Bukkit.getScheduler().runTaskLater(plugin, () -> {
                    for (Location loc : changed) {
                        Bukkit.getWorld("world").getBlockAt(loc).setType(Material.AIR);
                    }
                    changed.clear();
                }, finalDelay+50);

            }
        }

        return true;
    }
}