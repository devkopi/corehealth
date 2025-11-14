package org.ccoding.corehealth;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class CoreHealthCommands implements CommandExecutor {

    private final CoreHealth plugin;

    public CoreHealthCommands(CoreHealth plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        String prefix = plugin.getMessages().getPrefix();

        if (args.length == 0) {
            sender.sendMessage(prefix + ChatColor.YELLOW + "Use /corehealth help");
            return true;
        }

        // HELP
        if (args[0].equalsIgnoreCase("help")) {

            sender.sendMessage(ChatColor.RESET + "");
            sender.sendMessage(prefix + ChatColor.YELLOW + "Available Commands:");
            sender.sendMessage(ChatColor.RESET + "");

            sender.sendMessage(ChatColor.AQUA + "/corehealth reload" + ChatColor.GRAY + " - Reload plugin configuration.");
            sender.sendMessage(ChatColor.AQUA + "/feed" + ChatColor.GRAY + " - Refill your hunger.");
            sender.sendMessage(ChatColor.AQUA + "/health" + ChatColor.GRAY + " - Refill your health.");


            if (sender.hasPermission("corehealth.reload")) {
                sender.sendMessage(ChatColor.AQUA + "/corehealth reload" + ChatColor.GRAY + " - Reload plugin configuration.");
            }

            sender.sendMessage(ChatColor.RESET + "");
            return true;
        }

        // RELOAD
        if (args[0].equalsIgnoreCase("reload")) {

            if (!sender.hasPermission("corehealth.reload")) {
                sender.sendMessage(prefix + plugin.getMessages().getNoPermission());
                return true;
            }

            // Se recarga la configuración del plugin y se envía:
            plugin.reloadConfig();
            sender.sendMessage(prefix + plugin.getMessages().reloadSuccesful());
            return true;
        }

        // No se reconoce el comando se envía esto:
        sender.sendMessage(prefix + plugin.getMessages().unknownCommand());
        return true;
    }
}