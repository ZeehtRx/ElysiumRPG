package com.elysium.rpg.model;

/**
 * Musuh cepat dengan critical menengah.
 */
public final class Goblin extends Enemy {
    private static final int HP = 50;
    private static final int ATTACK = 10;
    private static final int DEFENSE = 4;
    private static final int MANA = 0;
    private static final int EXP_REWARD = 25;
    private static final int GOLD_REWARD = 20;
    private static final double CRIT_CHANCE = 0.07;
    private static final double CRIT_MULTIPLIER = 1.4;

    public Goblin() {
        super("Goblin", HP, ATTACK, DEFENSE, MANA, EXP_REWARD, GOLD_REWARD, "Monster");
        getCharacter().setCritChance(CRIT_CHANCE);
        getCharacter().setCritMultiplier(CRIT_MULTIPLIER);
    }

    @Override
    public String getSpecialName() {
        return "Ambush - goblin menyerang dari bayang-bayang.";
    }

    @Override
    public String getSpriteKey() {
        return "goblin";
    }
}
