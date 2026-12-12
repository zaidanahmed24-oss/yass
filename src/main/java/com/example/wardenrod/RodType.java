package com.example.wardenrod;

import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;

import java.util.List;

/** Every special fishing rod, with how it looks in the GUI. */
public enum RodType {

    WARDEN("Warden Rod", NamedTextColor.DARK_AQUA, Material.SCULK_SHRIEKER,
            List.of("Reel in to summon a buffed Warden",
                    "at the bobber.",
                    "",
                    "Strength II · Speed II")),

    KIT("Kit Rod", NamedTextColor.AQUA, Material.DIAMOND_CHESTPLATE,
            List.of("Reel in to receive a full",
                    "diamond SMP PvP kit.",
                    "",
                    "WARNING: wipes your whole inventory,",
                    "armor and offhand first!")),

    ARMY("Army Rod", NamedTextColor.GOLD, Material.GOLDEN_AXE,
            List.of("Reel in to call " + ArmySpawner.BRUTE_COUNT + " Piglin Brutes",
                    "and " + ArmySpawner.ZOMBIE_COUNT + " maxed netherite Zombies.",
                    "",
                    "Strength II · Speed II",
                    "They will never hit you."));

    public final String displayName;
    public final NamedTextColor color;
    public final Material icon;
    public final List<String> description;

    RodType(String displayName, NamedTextColor color, Material icon, List<String> description) {
        this.displayName = displayName;
        this.color = color;
        this.icon = icon;
        this.description = description;
    }

    public static RodType fromString(String s) {
        for (RodType t : values()) if (t.name().equalsIgnoreCase(s)) return t;
        return null;
    }
}
