package com.iafenvoy.cheque;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

import java.util.Arrays;
import java.util.List;

public final class ChequeTabCompleter {
    public static List<String> onTabComplete(CommandSender sender, Command cmd, String label, String[] args) {
        if (args.length == 1) return Arrays.asList("deposit", "withdraw", "create");
        return List.of();
    }
}
