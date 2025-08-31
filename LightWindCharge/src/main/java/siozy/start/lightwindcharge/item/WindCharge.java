package siozy.start.lightwindcharge.item;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import org.novasparkle.lunaspring.API.menus.items.NonMenuItem;
import org.novasparkle.lunaspring.API.util.service.managers.NBTManager;
import siozy.start.lightwindcharge.config.Config;

public class WindCharge extends NonMenuItem {
    private final String id;
    public WindCharge(ConfigurationSection section) {
        super(section);
        NBTManager.setString(this.getItemStack(), "lightwindcharge", "windcharge");
        this.id = section.getName();
    }

    public static WindCharge createItem(String id) {
        return new WindCharge(Config.getSection("item." + id));
    }

    public static boolean isCustomItem(ItemStack itemStack) {
        return itemStack != null && !itemStack.getType().isAir() && NBTManager.hasTag(itemStack, "lightwindcharge");
    }
}
