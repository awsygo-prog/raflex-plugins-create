package me.raflex.demo;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("RaflexDemoPlugin enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("RaflexDemoPlugin disabled!");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("raflexinfo")) {
            sender.sendMessage("§b[Raflex] §aPlugin is active and built via GitHub!");
            return true;
        }
        return false;
    }
}
