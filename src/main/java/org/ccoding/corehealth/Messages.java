package org.ccoding.corehealth;

import com.sun.imageio.plugins.common.SingleTileRenderedImage;
import org.bukkit.ChatColor;

public class Messages {

    private final CoreHealth plugin;

    public Messages(CoreHealth plugin) {
        this.plugin = plugin;
    }

    // Obtiene el prefijo desde el config.yml
    public String getPrefix() {
        return ChatColor.translateAlternateColorCodes('&',
                plugin.getConfig().getString("prefix", "&b[CoreHealth]&7 » "));
    }

    // Mensaje generico sin permisos
    public String getNoPermission() {
        return ChatColor.translateAlternateColorCodes('&',
                plugin.getConfig().getString("messages.no_permission", "&cYou don't have permission to do that."));
    }

    // Mensaje para cuando un jugador no está conectado
    public String getPlayerNotFound() {
        return ChatColor.translateAlternateColorCodes('&',
                plugin.getConfig().getString("messages.player_not_found", "&cThat player is not online."));
    }

    // Mensaje de Reload para el | plugin
    public  String reloadSuccesful() {
        return ChatColor.translateAlternateColorCodes('&',
            plugin.getConfig().getString("messages.reload_succes", "&aConfiguration reloaded successfully!"));

    }

    // Mensaje de Comando desconocido | plugin
    public String unknownCommand() {
        return ChatColor.translateAlternateColorCodes('&',
                plugin.getConfig().getString("messages.unknown_command", "&cUnknown command. Use /corehealth help"));
    }


    // Jugador no se encuentra conectado
    public String ConnectedPlayer() {
        return ChatColor.translateAlternateColorCodes('&',
                plugin.getConfig().getString("messages.connected_player", "&cYou must specify a connected player."));
    }

    // Mensaje que pertenece al comando /feed
    public String HungerBarFull() {
        return ChatColor.translateAlternateColorCodes('&',
                plugin.getConfig().getString("messages.hunger_bar_full", "&cYour hunger bar is already full."));
    }


    // Mensaje que pertenece al comando /feed
    public String FullyFed() {
        return ChatColor.translateAlternateColorCodes('&',
                plugin.getConfig().getString("messages.fully_fed", "&aYou have been fully fed."));
    }

    // Mensaje que pertenece al comando /health
    public  String HealthBarFull() {
        return ChatColor.translateAlternateColorCodes('&',
                plugin.getConfig().getString("messages.health_bar_full", "&cYour health bar is already full."));
    }

    // Mensaje que pertenece al comando /health
    public String FullyHealth() {
        return ChatColor.translateAlternateColorCodes('&',
                plugin.getConfig().getString("messages.fully_health", "&aYou have fully restored your health."));
    }



}
