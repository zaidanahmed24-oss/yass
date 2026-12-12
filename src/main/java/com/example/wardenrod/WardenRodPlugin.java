package com.example.wardenrod;

import org.bukkit.NamespacedKey;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class WardenRodPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        NamespacedKey typeKey = new NamespacedKey(this, "rod_type");
        NamespacedKey legacyWardenKey = new NamespacedKey(this, "warden_rod");
        NamespacedKey wardenKey = new NamespacedKey(this, "buffed_warden");
        NamespacedKey ownerKey = new NamespacedKey(this, "army_owner");

        RodItem rodItem = new RodItem(typeKey, legacyWardenKey);
        ArmySpawner army = new ArmySpawner(ownerKey);

        PluginCommand cmd = getCommand("rods");
        if (cmd != null) {
            WardenRodCommand executor = new WardenRodCommand(rodItem);
            cmd.setExecutor(executor);
            cmd.setTabCompleter(executor);
        }

        var pm = getServer().getPluginManager();
        pm.registerEvents(new RodGuiListener(rodItem), this);
        pm.registerEvents(new FishListener(this, rodItem, wardenKey, army), this);
        pm.registerEvents(new ArmyProtectionListener(ownerKey), this);

        getLogger().info("Fishing rods enabled: warden, kit, army.");
    }
}
