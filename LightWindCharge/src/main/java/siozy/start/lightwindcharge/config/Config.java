package siozy.start.lightwindcharge.config;

import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.novasparkle.lunaspring.API.configuration.IConfig;
import siozy.start.lightwindcharge.LightWindCharge;

public class Config {
    private static IConfig config;

    public static void init() {
        LightWindCharge.getInstance().saveDefaultConfig();
        config = new IConfig(LightWindCharge.getInstance());
    }

    public static void reload() {
        config.reload(LightWindCharge.getInstance());
    }

    public static void sendMessage(CommandSender sender, String id, String...rpl) {
        config.sendMessage(sender, id, rpl);
    }

    public static String getString(String path) {
        return config.getString(path);
    }

    public static ConfigurationSection getSection(String path) {
        return config.getSection(path);
    }

    public static double getDouble(String path) {
        return config.getDouble(path);
    }
}
