package org.ccoding.corehealth;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;

public class Health implements CommandExecutor {

    private final CoreHealth plugin;

    public Health(CoreHealth plugin) {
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

        // /health (jugador) -> healar a otro jugador (requiere permiso)
        if (args.length >= 1) {
            if (!ejecutor.hasPermission("corehealth.health.others")) {
                ejecutor.sendMessage(prefix + plugin.getMessages().getNoPermission());
                return true;
            }

            String objetivoNombre = args[0];
            Player objetivo = Bukkit.getPlayerExact(objetivoNombre);

            if (objetivo == null) {
                ejecutor.sendMessage(prefix + plugin.getMessages().ConnectedPlayer());
                return true;
            }

            double saludMaxObjetivo = objetivo.getMaxHealth();

            // Se valida si la persona a la que se le aplica el comando tiene la vida llena.
            if (objetivo.getHealth() >= saludMaxObjetivo) {
                if (objetivo.equals(ejecutor)) {
                    ejecutor.sendMessage(prefix + plugin.getMessages().HealthBarFull());
                } else {
                    ejecutor.sendMessage(prefix + ChatColor.RED + objetivo.getName() + " already has a full health bar.");
                }
                return true;
            }

            objetivo.setHealth(saludMaxObjetivo);

            if (objetivo.equals(ejecutor)) {
                ejecutor.sendMessage(prefix + plugin.getMessages().HealthBarFull());
            } else {
                ejecutor.sendMessage(prefix + ChatColor.GREEN + "You have fully healed " + ChatColor.YELLOW + objetivo.getName() + ChatColor.GREEN + ".");
                objetivo.sendMessage(prefix + ChatColor.GREEN + "You have been healed by " + ChatColor.YELLOW + ejecutor.getName() + ChatColor.GREEN + ".");
            }

            return true;
        }

        // /health -> sin argumentos
        double saludMax = ejecutor.getMaxHealth();
        double saludActual = ejecutor.getHealth();

        if (saludActual >= saludMax) {
            ejecutor.sendMessage(prefix + plugin.getMessages().HealthBarFull());
            return true;
        } else {
            ejecutor.setHealth(saludMax);
            ejecutor.sendMessage(prefix + plugin.getMessages().FullyHealth());
            return true;
        }
    }
}
