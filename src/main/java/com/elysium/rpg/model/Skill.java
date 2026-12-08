package com.elysium.rpg.model;

/**
 * Definisi skill. Satu skill bisa bersifat damage atau healing.
 */
public final class Skill {
    private final String name;
    private final String description;
    private final int manaCost;
    private final int damageMultiplier;
    private final int healAmount;

    public Skill(String name, String description, int manaCost, int damageMultiplier, int healAmount) {
        this.name = name;
        this.description = description;
        this.manaCost = manaCost;
        this.damageMultiplier = damageMultiplier;
        this.healAmount = healAmount;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getManaCost() {
        return manaCost;
    }

    public int getDamageMultiplier() {
        return damageMultiplier;
    }

    public int getHealAmount() {
        return healAmount;
    }

    public boolean isHealing() {
        return healAmount > 0;
    }

    @Override
    public String toString() {
        return name + " (" + manaCost + " MP) - " + description;
    }
}
