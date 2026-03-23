package com.iafenvoy.cheque;

import net.milkbowl.vault.economy.Economy;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.Nullable;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public record ChequeData(double amount, String creator, long createTime) {
    public static final String SERVER = "[Server]";
    private static final NamespacedKey CHEQUE_AMOUNT = new NamespacedKey("chequetools", "amount");
    private static final NamespacedKey CHEQUE_CREATOR = new NamespacedKey("chequetools", "creator");
    private static final NamespacedKey CHEQUE_TIME = new NamespacedKey("chequetools", "time");

    public ChequeData(double amount, String creator) {
        this(amount, creator, System.currentTimeMillis());
    }

    public boolean withdrawCheque(Player player) {
        Economy economy = ChequeTools.getEconomy();
        if (Objects.equals(this.creator, SERVER)) {
            economy.depositPlayer(player, this.amount);
            player.sendMessage("Deposited " + this.amount + " to your account.");
            return true;
        }
        OfflinePlayer creator = player.getServer().getOfflinePlayer(this.creator);
        if (economy.has(creator, this.amount)) {
            economy.withdrawPlayer(creator, this.amount);
            economy.depositPlayer(player, this.amount);
            player.sendMessage("Deposited " + this.amount + " to your account.");
            return true;
        } else {
            player.sendMessage("Player " + this.creator + " don't have enough money to withdraw!");
            return false;
        }
    }

    @SuppressWarnings("deprecation")
    public ItemStack createCheque() {
        ItemStack stack = new ItemStack(Material.PAPER);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName("§6Cheque");
        List<String> lore = Arrays.asList(
                "§7Amount: §f" + this.amount,
                "§7Creator: §f" + this.creator,
                "§7Created: §f" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())
        );
        meta.setLore(lore);
        PersistentDataContainer data = meta.getPersistentDataContainer();
        data.set(CHEQUE_AMOUNT, PersistentDataType.DOUBLE, this.amount);
        data.set(CHEQUE_CREATOR, PersistentDataType.STRING, this.creator);
        data.set(CHEQUE_TIME, PersistentDataType.LONG, this.createTime);
        stack.setItemMeta(meta);
        return stack;
    }

    @Nullable
    public static ChequeData fromItemStack(ItemStack stack) {
        PersistentDataContainer data = stack.getItemMeta().getPersistentDataContainer();
        Double amount = data.get(CHEQUE_AMOUNT, PersistentDataType.DOUBLE);
        String creator = data.get(CHEQUE_CREATOR, PersistentDataType.STRING);
        Long createTime = data.get(CHEQUE_TIME, PersistentDataType.LONG);
        return amount != null && creator != null && createTime != null ? new ChequeData(amount, creator, createTime) : null;
    }
}
