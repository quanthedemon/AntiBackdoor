package com.example.antibackdoor;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.List;

public class AntiBackdoor extends JavaPlugin {

    private final List<String> blockedCommands = Arrays.asList(
        "op", "deop", "stop", "reload", "pl", "plugins", "bukkit:op", "minecraft:op"
    );

    @Override
    public void onEnable() {
        Bukkit.getLogger().info("[AntiBackdoor] Plugin enabled. Blocking dangerous commands.");
    }

    @Override
    public void onDisable() {
        Bukkit.getLogger().info("[AntiBackdoor] Plugin disabled.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (blockedCommands.contains(label.toLowerCase())) {
            sender.sendMessage(ChatColor.RED + "This command is blocked by AntiBackdoor.");
            if (sender instanceof Player) {
                ((Player) sender).sendMessage(ChatColor.RED + "You cannot use this command.");
            }
            return true;
        }
        return false;
    }
}
