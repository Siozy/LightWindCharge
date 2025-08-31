package siozy.start.lightwindcharge;

import org.bukkit.plugin.java.JavaPlugin;
import org.novasparkle.lunaspring.API.commands.LunaExecutor;
import org.novasparkle.lunaspring.LunaPlugin;
import siozy.start.lightwindcharge.config.Config;
import siozy.start.lightwindcharge.handlers.UseHandler;

public final class LightWindCharge extends LunaPlugin {
    private static LightWindCharge instance;

    @Override
    public void onEnable() {
        instance = this;

        super.onEnable();

        Config.init();
        registerListeners(new UseHandler());
        LunaExecutor.initialize(this, "#.commands");

    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    public static LightWindCharge getInstance() {
        return instance;
    }
}
