package com.kairo.welcome;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class KairoWelcome extends JavaPlugin implements Listener {
    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(this, this);
    }

    private String format(String message, Player player) {
        return ChatColor.translateAlternateColorCodes('&', message
            .replace("%player%", player.getName())
            .replace("%online%", String.valueOf(Bukkit.getOnlinePlayers().size()))
            .replace("%max%", String.valueOf(Bukkit.getMaxPlayers())));
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        for (String line : getConfig().getStringList("welcome.chat")) {
            player.sendMessage(format(line, player));
        }
        player.sendTitle(format(getConfig().getString("welcome.title", "&d¡BIENVENIDO!"), player),
            format(getConfig().getString("welcome.subtitle", "Kairo7SMP"), player), 10, 60, 20);
        String sound = getConfig().getString("welcome.sound", "minecraft:entity.player.levelup");
        if (sound != null && !sound.isBlank()) {
            player.playSound(player.getLocation(), sound, 1.0f, 1.0f);
        }
        if (!player.hasPlayedBefore()) {
            String message = getConfig().getString("first-join.message", "");
            if (!message.isBlank()) Bukkit.broadcastMessage(format(message, player));
        }
    }
}
