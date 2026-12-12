package com.example.wardenrod;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionType;

/**
 * Diamond SMP PvP kit. Wipes the player's whole inventory (including armor
 * and offhand) and replaces it with the kit. Edit the layout in apply().
 */
public final class KitGiver {

    private KitGiver() {}

    public static void apply(Player player) {
        PlayerInventory inv = player.getInventory();
        inv.clear();
        inv.setArmorContents(null);
        inv.setItemInOffHand(null);

        // ---- Armor ----
        inv.setHelmet(ench(Material.DIAMOND_HELMET,
                Enchantment.PROTECTION, 4, Enchantment.UNBREAKING, 3, Enchantment.MENDING, 1,
                Enchantment.RESPIRATION, 3, Enchantment.AQUA_AFFINITY, 1));
        inv.setChestplate(ench(Material.DIAMOND_CHESTPLATE,
                Enchantment.PROTECTION, 4, Enchantment.UNBREAKING, 3, Enchantment.MENDING, 1));
        inv.setLeggings(ench(Material.DIAMOND_LEGGINGS,
                Enchantment.PROTECTION, 4, Enchantment.UNBREAKING, 3, Enchantment.MENDING, 1));
        inv.setBoots(ench(Material.DIAMOND_BOOTS,
                Enchantment.PROTECTION, 4, Enchantment.UNBREAKING, 3, Enchantment.MENDING, 1,
                Enchantment.FEATHER_FALLING, 4, Enchantment.DEPTH_STRIDER, 3));
        inv.setItemInOffHand(ench(Material.SHIELD, Enchantment.UNBREAKING, 3, Enchantment.MENDING, 1));

        // ---- Hotbar (slots 0-8) ----
        inv.setItem(0, ench(Material.DIAMOND_SWORD,
                Enchantment.SHARPNESS, 5, Enchantment.UNBREAKING, 3, Enchantment.MENDING, 1,
                Enchantment.SWEEPING_EDGE, 3, Enchantment.LOOTING, 3));
        inv.setItem(1, ench(Material.DIAMOND_AXE,
                Enchantment.SHARPNESS, 5, Enchantment.EFFICIENCY, 5,
                Enchantment.UNBREAKING, 3, Enchantment.MENDING, 1));
        inv.setItem(2, new ItemStack(Material.ENDER_PEARL, 16));
        inv.setItem(3, new ItemStack(Material.GOLDEN_APPLE, 64));
        inv.setItem(4, potion(PotionType.STRONG_HEALING));
        inv.setItem(5, potion(PotionType.STRONG_HEALING));
        inv.setItem(6, new ItemStack(Material.WATER_BUCKET));
        inv.setItem(7, new ItemStack(Material.COBWEB, 64));
        inv.setItem(8, new ItemStack(Material.EXPERIENCE_BOTTLE, 64));

        // ---- Main inventory (slots 9-35) ----
        inv.setItem(9, ench(Material.DIAMOND_PICKAXE,
                Enchantment.EFFICIENCY, 5, Enchantment.UNBREAKING, 3, Enchantment.MENDING, 1));
        inv.setItem(10, ench(Material.BOW,
                Enchantment.POWER, 5, Enchantment.PUNCH, 2, Enchantment.FLAME, 1,
                Enchantment.INFINITY, 1, Enchantment.UNBREAKING, 3));
        inv.setItem(11, new ItemStack(Material.ARROW, 1));
        inv.setItem(12, new ItemStack(Material.ENDER_PEARL, 16));
        inv.setItem(13, new ItemStack(Material.OAK_PLANKS, 64));
        inv.setItem(14, new ItemStack(Material.WATER_BUCKET));
        inv.setItem(15, new ItemStack(Material.COOKED_BEEF, 64));

        // Pots: speed, strength, fire res, rest instant health II
        inv.setItem(16, potion(PotionType.STRONG_SWIFTNESS));
        inv.setItem(17, potion(PotionType.STRONG_SWIFTNESS));
        inv.setItem(18, potion(PotionType.STRONG_STRENGTH));
        inv.setItem(19, potion(PotionType.STRONG_STRENGTH));
        inv.setItem(20, potion(PotionType.LONG_FIRE_RESISTANCE));
        for (int slot = 21; slot <= 35; slot++) inv.setItem(slot, potion(PotionType.STRONG_HEALING));

        player.updateInventory();
    }

    private static ItemStack potion(PotionType type) {
        ItemStack pot = new ItemStack(Material.SPLASH_POTION);
        PotionMeta meta = (PotionMeta) pot.getItemMeta();
        meta.setBasePotionType(type);
        pot.setItemMeta(meta);
        return pot;
    }

    /** ench(material, enchant, level, enchant, level, ...) */
    static ItemStack ench(Material mat, Object... pairs) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        for (int i = 0; i + 1 < pairs.length; i += 2) {
            meta.addEnchant((Enchantment) pairs[i], (Integer) pairs[i + 1], true);
        }
        item.setItemMeta(meta);
        return item;
    }
}
