package siozy.start.lightwindcharge.commands;

import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.novasparkle.lunaspring.API.commands.LunaCompleter;
import org.novasparkle.lunaspring.API.commands.annotations.Check;
import org.novasparkle.lunaspring.API.commands.annotations.SubCommand;
import org.novasparkle.lunaspring.API.util.utilities.LunaMath;
import org.novasparkle.lunaspring.API.util.utilities.Utils;
import siozy.start.lightwindcharge.config.Config;
import siozy.start.lightwindcharge.item.WindCharge;

import java.util.List;

@SubCommand(appliedCommand = "lightwindcharge", commandIdentifiers = "give")
@Check(permissions = "#.give", flags = {})
public class GiveSubCommand implements LunaCompleter {
    // /lightwindcharge give [player] [id] [amount]
    @Override
    public List<String> tabComplete(CommandSender commandSender, List<String> list) {
        if (list.size() == 1) return Utils.getPlayerNicks(list.get(0));
        if (list.size() == 2) return Utils.tabCompleterFiltering(Config.getSection("item").getKeys(false), list.get(1));
        if (list.size() == 3) return List.of("1", "3", "<колво>");

        return null;
    }

    @Override
    public void invoke(CommandSender commandSender, String[] strings) {
        if (strings.length < 3) {
            Config.sendMessage(commandSender, "noArgs");
            return;
        }

        OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayerIfCached(strings[1]);
        String id = strings[2];
        int amount = LunaMath.toInt(strings[3]);

        if (offlinePlayer == null) {
            Config.sendMessage(commandSender, "playerNotFound", "input-%-" + strings[1]);
            return;
        }


        Player player = offlinePlayer.getPlayer();
        assert player != null;

        WindCharge item = WindCharge.createItem(id);
        item.setAmount(amount);
        item.give(player);
        Config.sendMessage(commandSender, "successGive", "target-%-" + player.getName(), "amount-%-" + amount, "display-%-" + item.getDisplayName());
        Config.sendMessage(player, "onGet", "display-%-" + item.getDisplayName(), "amount-%-" + amount);
    }
}
