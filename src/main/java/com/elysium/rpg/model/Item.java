package com.elysium.rpg.model;

/**
 * Base class untuk semua item. inheritance dipakai di sini supaya
 * Potion/Weapon/Armor tidak perlu membungkus field Item lagi.
 */
public abstract class Item implements Itemable {
    private final String name;
    private final String description;
    private final int price;

    protected Item(String name, String description, int price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " - " + description + " (" + price + " gold)";
    }
}
