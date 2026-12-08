package com.elysium.rpg.model;

/**
 * Jenis job dan stat dasarnya.
 */
public enum JobType {
    WARRIOR("Warrior", 150, 15, 10, 30),
    MAGE("Mage", 80, 20, 3, 120),
    ARCHER("Archer", 100, 12, 6, 60),
    ROGUE("Rogue", 90, 14, 5, 50);

    private final String displayName;
    private final int baseHp;
    private final int baseAttack;
    private final int baseDefense;
    private final int baseMana;

    JobType(String displayName, int baseHp, int baseAttack, int baseDefense, int baseMana) {
        this.displayName = displayName;
        this.baseHp = baseHp;
        this.baseAttack = baseAttack;
        this.baseDefense = baseDefense;
        this.baseMana = baseMana;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getBaseHp() {
        return baseHp;
    }

    public int getBaseAttack() {
        return baseAttack;
    }

    public int getBaseDefense() {
        return baseDefense;
    }

    public int getBaseMana() {
        return baseMana;
    }

    public String getSpriteKey() {
        return name().toLowerCase(java.util.Locale.ROOT);
    }

    @Override
    public String toString() {
        return displayName;
    }
}
