package com.elysium.rpg.model;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

/**
 * Tempat semua stat dasar. Player dan Enemy tetap memakai class ini lewat composition.
 * Property JavaFX dipakai supaya ProgressBar di UI bisa di-bind langsung.
 */
public final class Character {
    public static final double BASE_CRIT_CHANCE = 0.05;
    public static final double BASE_CRIT_MULTIPLIER = 1.5;

    private static final int MIN_DAMAGE = 1;

    private final String name;
    private final IntegerProperty hp = new SimpleIntegerProperty(this, "hp");
    private final IntegerProperty maxHp = new SimpleIntegerProperty(this, "maxHp");
    private final IntegerProperty attack = new SimpleIntegerProperty(this, "attack");
    private final IntegerProperty defense = new SimpleIntegerProperty(this, "defense");
    private final IntegerProperty mana = new SimpleIntegerProperty(this, "mana");
    private final IntegerProperty maxMana = new SimpleIntegerProperty(this, "maxMana");
    private final IntegerProperty level = new SimpleIntegerProperty(this, "level", 1);
    private final DoubleProperty critChance =
            new SimpleDoubleProperty(this, "critChance", BASE_CRIT_CHANCE);
    private final DoubleProperty critMultiplier =
            new SimpleDoubleProperty(this, "critMultiplier", BASE_CRIT_MULTIPLIER);

    public Character(String name, int maxHp, int attack, int defense, int maxMana) {
        this.name = name;
        this.maxHp.set(maxHp);
        this.hp.set(maxHp);
        this.attack.set(attack);
        this.defense.set(defense);
        this.maxMana.set(maxMana);
        this.mana.set(maxMana);
    }

    public boolean isAlive() {
        return hp.get() > 0;
    }

    /**
     * @return damage nyata yang benar-benar masuk ke HP
     */
    public int takeDamage(int rawDamage) {
        int real = Math.max(MIN_DAMAGE, rawDamage - defense.get());
        hp.set(Math.max(0, hp.get() - real));
        return real;
    }

    /**
     * @return jumlah HP yang benar-benar bertambah
     */
    public int heal(int amount) {
        if (amount <= 0) {
            return 0;
        }
        int before = hp.get();
        hp.set(Math.min(maxHp.get(), before + amount));
        return hp.get() - before;
    }

    public boolean spendMana(int amount) {
        if (amount < 0 || amount > mana.get()) {
            return false;
        }
        mana.set(mana.get() - amount);
        return true;
    }

    public int restoreMana(int amount) {
        if (amount <= 0) {
            return 0;
        }
        int before = mana.get();
        mana.set(Math.min(maxMana.get(), before + amount));
        return mana.get() - before;
    }

    public void levelUp(int hpBonus, int atkBonus, int defBonus, int manaBonus) {
        level.set(level.get() + 1);
        maxHp.set(maxHp.get() + hpBonus);
        hp.set(maxHp.get());
        attack.set(attack.get() + atkBonus);
        defense.set(defense.get() + defBonus);
        maxMana.set(maxMana.get() + manaBonus);
        mana.set(maxMana.get());
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp.get();
    }

    public int getMaxHp() {
        return maxHp.get();
    }

    public int getAttack() {
        return attack.get();
    }

    public int getDefense() {
        return defense.get();
    }

    public int getMana() {
        return mana.get();
    }

    public int getMaxMana() {
        return maxMana.get();
    }

    public int getLevel() {
        return level.get();
    }

    public double getCritChance() {
        return critChance.get();
    }

    public double getCritMultiplier() {
        return critMultiplier.get();
    }

    public void setCritChance(double critChance) {
        this.critChance.set(critChance);
    }

    public void setCritMultiplier(double critMultiplier) {
        this.critMultiplier.set(critMultiplier);
    }

    public IntegerProperty hpProperty() {
        return hp;
    }

    public IntegerProperty maxHpProperty() {
        return maxHp;
    }

    public IntegerProperty attackProperty() {
        return attack;
    }

    public IntegerProperty defenseProperty() {
        return defense;
    }

    public IntegerProperty manaProperty() {
        return mana;
    }

    public IntegerProperty maxManaProperty() {
        return maxMana;
    }

    public IntegerProperty levelProperty() {
        return level;
    }

    public DoubleProperty critChanceProperty() {
        return critChance;
    }

    public DoubleProperty critMultiplierProperty() {
        return critMultiplier;
    }
}
