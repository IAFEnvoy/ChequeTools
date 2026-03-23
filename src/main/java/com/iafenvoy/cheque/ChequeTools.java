package com.iafenvoy.cheque;

import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;
import java.util.function.Supplier;

public final class ChequeTools extends JavaPlugin {
    private static Supplier<Economy> ECONOMY;

    @Override
    public void onEnable() {
        if (this.getServer().getPluginManager().getPlugin("Vault") == null) {
            this.getLogger().severe("Vault economy not found! Disabling plugin.");
            this.getServer().getPluginManager().disablePlugin(this);
            return;
        }
        ECONOMY = () -> Objects.requireNonNull(this.getServer().getServicesManager().getRegistration(Economy.class)).getProvider();
        Objects.requireNonNull(this.getCommand("cheque")).setExecutor(ChequeCommand::onCommand);
        Objects.requireNonNull(this.getCommand("cheque")).setTabCompleter(ChequeTabCompleter::onTabComplete);
        this.getLogger().info("ChequeTools has been enabled!");
    }

    @Override
    public void onDisable() {
        this.getLogger().info("ChequeTools has been disabled!");
        ECONOMY = null;
    }

    public static Economy getEconomy() {
        return ECONOMY.get();
    }
}
