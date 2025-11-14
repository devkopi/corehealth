package org.ccoding.corehealth;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;

public class Feed implements CommandExecutor {

    private final CoreHealth plugin;
    private static final int comidaMax = 20;

    public Feed(CoreHealth plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        String prefix = plugin.getMessages().getPrefix();

        // Rechazar cualquier ejecución que no venga de un jugador
        if (!(sender instanceof Player)) {
            sender.sendMessage(prefix + ChatColor.RED + "This command can only be executed by a player.");
            return true;
        }

        // Tomá este objeto sender y tratálo como un Player, así puedo usar sus métodos
        Player ejecutor = (Player) sender;

        // /feed (jugador) -> alimentar a otro jugador (requiere permiso)
        if (args.length >= 1) {
            if (!ejecutor.hasPermission("corehealth.feed.others")) {
                ejecutor.sendMessage(prefix + plugin.getMessages().getNoPermission());
                return true;
            }

            String objetivoNombre = args[0];
            Player objetivo = Bukkit.getPlayerExact(objetivoNombre);

            if (objetivo == null) {
                ejecutor.sendMessage(prefix + plugin.getMessages().ConnectedPlayer());
                return true;
            }

            // Se valida si la persona tiene la comida llena.
            if (objetivo.getFoodLevel() >= comidaMax) {
                if (objetivo.equals(ejecutor)) {
                    ejecutor.sendMessage(prefix + plugin.getMessages().HungerBarFull());
                } else {
                    ejecutor.sendMessage(prefix + ChatColor.GREEN + objetivo.getName() + " already has a full feed bar.");
                }
                return true;
            }

            objetivo.setFoodLevel(comidaMax);
            objetivo.setSaturation(20);

            // Para rellenar la comida de otra persona se ejecuta esto: y se envian los mensajes
            if (objetivo.equals(ejecutor)) {
                ejecutor.sendMessage(prefix + plugin.getMessages().FullyFed());
            } else {
                ejecutor.sendMessage(prefix + ChatColor.GREEN + "You have fully fed " + ChatColor.YELLOW + objetivo.getName() + ChatColor.GREEN + ".");
                objetivo.sendMessage(prefix + ChatColor.GREEN + "You have been fed by " + ChatColor.YELLOW + ejecutor.getName() + ChatColor.GREEN + ".");
            }

            return true;
        }

        // /feed -> sin argumentos
        int comidaActual = ejecutor.getFoodLevel();

        if (comidaActual >= comidaMax) {
            ejecutor.sendMessage(prefix + plugin.getMessages().HungerBarFull());
            return true;
        } else {
            ejecutor.setFoodLevel(comidaMax);
            ejecutor.setSaturation(20);

            ejecutor.sendMessage(prefix + plugin.getMessages().FullyFed());
            return true;
        }
    }
}
