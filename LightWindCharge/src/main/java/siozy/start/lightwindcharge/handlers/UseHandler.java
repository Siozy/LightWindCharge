package siozy.start.lightwindcharge.handlers;

import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;
import org.novasparkle.lunaspring.API.util.utilities.AnnounceUtils;
import siozy.start.lightwindcharge.config.Config;
import siozy.start.lightwindcharge.item.WindCharge;

public class UseHandler implements Listener {

    @EventHandler
    public void onUse(PlayerInteractEvent e) {
        if (!e.getAction().name().contains("RIGHT")) return;

        Player player = e.getPlayer();
        ItemStack item = e.getItem();

        if (!WindCharge.isCustomItem(item)) return;

        if (player.hasCooldown(item.getType())) {
            Config.sendMessage(player, "youAreInCooldown", "timeLeft-%-" + player.getCooldown(item.getType()) / 20);
            return;
        }
        e.setCancelled(true);

        ConfigurationSection settingsSection = Config.getSection("item.windcharge.settings");

        Sound sound = Sound.valueOf(settingsSection.getString("sound.soundType"));

        player.getWorld().spawnParticle(Particle.EXPLOSION_NORMAL, player.getLocation(), 10, 0.5, 0.5, 0.5, 0.5);

        for (Player p : player.getWorld().getNearbyPlayers(player.getLocation(), settingsSection.getInt("sound.soundRadius"))) AnnounceUtils.sound(p, sound);

        Vector direction = player.getLocation().getDirection().normalize();
        direction.setY((settingsSection.getDouble("verticalPower")));
        Vector boost = direction.multiply(settingsSection.getInt("horizontalPower"));
        player.setVelocity(player.getVelocity().add(boost));
        item.setAmount(item.getAmount() - 1);
        player.setCooldown(item.getType(), settingsSection.getInt("cooldown") * 20);
    }
}
