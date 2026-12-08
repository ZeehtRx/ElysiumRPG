package com.elysium.rpg.model;

import java.util.List;

/**
 * Daftar item yang dijual di toko. Semua angka ada di sini sebagai konstanta.
 */
public final class ShopCatalog {
    private static final int SMALL_POTION_HEAL = 30;
    private static final int SMALL_POTION_PRICE = 20;
    private static final int MEDIUM_POTION_HEAL = 60;
    private static final int MEDIUM_POTION_PRICE = 40;
    private static final int LARGE_POTION_HEAL = 100;
    private static final int LARGE_POTION_PRICE = 70;
    private static final int MIRACLE_POTION_HEAL = 180;
    private static final int MIRACLE_POTION_PRICE = 180;

    private static final int SMALL_ETHER_MANA = 20;
    private static final int SMALL_ETHER_PRICE = 25;
    private static final int LARGE_ETHER_MANA = 60;
    private static final int LARGE_ETHER_PRICE = 80;

    private static final int ELIXIR_HEAL = 120;
    private static final int ELIXIR_MANA = 60;
    private static final int ELIXIR_PRICE = 260;

    private static final int WOODEN_SWORD_ATK = 3;
    private static final int WOODEN_SWORD_PRICE = 30;
    private static final int IRON_SWORD_ATK = 8;
    private static final int IRON_SWORD_PRICE = 80;
    private static final int STEEL_SWORD_ATK = 15;
    private static final int STEEL_SWORD_PRICE = 150;
    private static final int FLAME_BLADE_ATK = 22;
    private static final int FLAME_BLADE_PRICE = 260;
    private static final int FIRE_STAFF_ATK = 28;
    private static final int FIRE_STAFF_PRICE = 340;
    private static final int HUNTER_BOW_ATK = 18;
    private static final int HUNTER_BOW_PRICE = 200;
    private static final int SHADOW_DAGGER_ATK = 24;
    private static final int SHADOW_DAGGER_PRICE = 300;

    private static final int CLOTH_ROBE_DEF = 3;
    private static final int CLOTH_ROBE_PRICE = 35;
    private static final int LEATHER_ARMOR_DEF = 6;
    private static final int LEATHER_ARMOR_PRICE = 60;
    private static final int CHAIN_MAIL_DEF = 10;
    private static final int CHAIN_MAIL_PRICE = 120;
    private static final int PLATE_ARMOR_DEF = 15;
    private static final int PLATE_ARMOR_PRICE = 190;
    private static final int SHADOW_CLOAK_DEF = 12;
    private static final int SHADOW_CLOAK_PRICE = 230;

    private ShopCatalog() {
    }

    public static List<Itemable> items() {
        return List.of(
                new Potion("Small Potion", SMALL_POTION_HEAL, SMALL_POTION_PRICE),
                new Potion("Medium Potion", MEDIUM_POTION_HEAL, MEDIUM_POTION_PRICE),
                new Potion("Large Potion", LARGE_POTION_HEAL, LARGE_POTION_PRICE),
                new Potion("Miracle Potion", MIRACLE_POTION_HEAL, MIRACLE_POTION_PRICE),
                new Ether("Small Ether", SMALL_ETHER_MANA, SMALL_ETHER_PRICE),
                new Ether("Large Ether", LARGE_ETHER_MANA, LARGE_ETHER_PRICE),
                new Elixir("Elixir", ELIXIR_HEAL, ELIXIR_MANA, ELIXIR_PRICE),

                new Weapon("Wooden Sword", WOODEN_SWORD_ATK, WOODEN_SWORD_PRICE),
                new Weapon("Iron Sword", IRON_SWORD_ATK, IRON_SWORD_PRICE),
                new Weapon("Steel Sword", STEEL_SWORD_ATK, STEEL_SWORD_PRICE),
                new Weapon("Flame Blade", FLAME_BLADE_ATK, FLAME_BLADE_PRICE),
                new Weapon("Fire Staff", FIRE_STAFF_ATK, FIRE_STAFF_PRICE),
                new Weapon("Hunter Bow", HUNTER_BOW_ATK, HUNTER_BOW_PRICE),
                new Weapon("Shadow Dagger", SHADOW_DAGGER_ATK, SHADOW_DAGGER_PRICE),

                new Armor("Cloth Robe", CLOTH_ROBE_DEF, CLOTH_ROBE_PRICE),
                new Armor("Leather Armor", LEATHER_ARMOR_DEF, LEATHER_ARMOR_PRICE),
                new Armor("Chain Mail", CHAIN_MAIL_DEF, CHAIN_MAIL_PRICE),
                new Armor("Plate Armor", PLATE_ARMOR_DEF, PLATE_ARMOR_PRICE),
                new Armor("Shadow Cloak", SHADOW_CLOAK_DEF, SHADOW_CLOAK_PRICE)
        );
    }

    public static Itemable startingWoodenSword() {
        return new Weapon("Wooden Sword", WOODEN_SWORD_ATK, WOODEN_SWORD_PRICE);
    }

    public static Itemable startingSmallPotion() {
        return new Potion("Small Potion", SMALL_POTION_HEAL, SMALL_POTION_PRICE);
    }
}
