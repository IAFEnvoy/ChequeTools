package com.iafenvoy.cheque;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public final class ChequeCommand {
    public static boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("This command can only be used by players.");
            return false;
        }

        if (args.length == 0) {
            player.sendMessage("Usage: /cheque deposit <amount> | /cheque withdraw | /cheque create <amount> [creator]");
            return false;
        }

        String subCommand = args[0].toLowerCase();

        switch (subCommand) {
            case "deposit":
                if (!player.hasPermission("chequetools.deposit")) {
                    player.sendMessage("You don't have permission to use this command.");
                    return false;
                }
                if (args.length < 2) {
                    player.sendMessage("Usage: /cheque deposit <amount>");
                    return false;
                }
                try {
                    double amount = Double.parseDouble(args[1]);
                    if (amount <= 0) {
                        player.sendMessage("Amount must be positive.");
                        return false;
                    }
                    ItemStack cheque = new ChequeData(amount, player.getName()).createCheque();
                    player.getInventory().addItem(cheque);
                    player.sendMessage("Cheque created for " + amount + ".");
                    return true;
                } catch (NumberFormatException e) {
                    player.sendMessage("Invalid amount.");
                }
                break;

            case "withdraw":
                if (!player.hasPermission("chequetools.withdraw")) {
                    player.sendMessage("You don't have permission to use this command.");
                    return false;
                }
                ItemStack stack = player.getInventory().getItemInMainHand();
                if (stack.getType() != Material.PAPER) {
                    player.sendMessage("You must hold a cheque in your main hand.");
                    return false;
                }
                ChequeData data = ChequeData.fromItemStack(stack);
                if (data == null) {
                    player.sendMessage("This is not a valid cheque.");
                    return false;
                }
                if (data.withdrawCheque(player)) player.getInventory().setItemInMainHand(null);
                return true;
            case "create":
                if (!player.hasPermission("chequetools.create")) {
                    player.sendMessage("You don't have permission to use this command.");
                    return false;
                }
                if (args.length < 2) {
                    player.sendMessage("Usage: /cheque create <amount> [creator]");
                    return false;
                }
                try {
                    double createAmount = Double.parseDouble(args[1]);
                    if (createAmount <= 0) {
                        player.sendMessage("Amount must be positive.");
                        return false;
                    }
                    String creator = args.length > 2 ? args[2] : ChequeData.SERVER;
                    ItemStack cheque = new ChequeData(createAmount, creator).createCheque();
                    player.getInventory().addItem(cheque);
                    player.sendMessage("Cheque created for " + createAmount + " by " + creator + ".");
                    return true;
                } catch (NumberFormatException e) {
                    player.sendMessage("Invalid amount.");
                }
                break;

            default:
                player.sendMessage("Unknown subcommand. Use deposit, withdraw, or create.");
                break;
        }
        return false;
    }
}
