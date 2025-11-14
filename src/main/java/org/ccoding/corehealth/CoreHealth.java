package org.ccoding.corehealth;

import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public final class CoreHealth extends JavaPlugin {

    private static CoreHealth instance;
    private Messages messages;
    @Override
    public void onEnable() {
        // Crea el archivo config.yml en la carpeta del plugin
        instance = this;
        saveDefaultConfig();

        // Inicializamos la clase Messages
        messages = new Messages(this);

        // Carga de los comandos PRINCIPALES
        getCommand("feed").setExecutor(new Feed(this));
        getCommand("health").setExecutor(new Health(this));

        // Carga de los subcomandos
        getCommand("corehealth").setExecutor(new CoreHealthCommands(this));


    }

    public static CoreHealth getInstance() {
        return instance;
    }

    public Messages getMessages() {
        return messages;
    }

    @Override
    public void onDisable() {
        // Cierre y descarga
        getLogger().info("Plugin desactivado correctamente.");
    }
}
