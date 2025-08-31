package siozy.start.lightwindcharge.commands;

import org.bukkit.command.CommandSender;
import org.novasparkle.lunaspring.API.commands.Invocation;
import org.novasparkle.lunaspring.API.commands.annotations.Check;
import org.novasparkle.lunaspring.API.commands.annotations.SubCommand;
import siozy.start.lightwindcharge.config.Config;

@SubCommand(appliedCommand = "lightwindcharge", commandIdentifiers = "reload")
@Check(permissions = "#.reload", flags = {})
public class ReloadSubCommand implements Invocation {
    @Override
    public void invoke(CommandSender commandSender, String[] strings) {
        if (strings.length < 1) {
            Config.sendMessage(commandSender, "noArgs");
            return;
        }

        Config.reload();
        Config.sendMessage(commandSender, "reloaded");
    }
}
