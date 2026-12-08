package com.elysium.rpg.model;

/** Musuh malam bertipe sihir. */
public final class Wraith extends Enemy {
    private static final int HP = 90;
    private static final int ATTACK = 18;
    private static final int DEFENSE = 8;
    private static final int EXP_REWARD = 50;
    private static final int GOLD_REWARD = 45;
    private static final double CRIT_CHANCE = 0.11;
    private static final double CRIT_MULTIPLIER = 1.7;

    public Wraith() {
        super("Wraith", HP, ATTACK, DEFENSE, 60, EXP_REWARD, GOLD_REWARD, "Monster");
        getCharacter().setCritChance(CRIT_CHANCE);
        getCharacter().setCritMultiplier(CRIT_MULTIPLIER);
    }

    @Override
    public String getSpecialName() {
        return "Shadow Drain - menyerap MP korbannya.";
    }

    @Override
    public String getSpriteKey() {
        return "wraith";
    }
}
