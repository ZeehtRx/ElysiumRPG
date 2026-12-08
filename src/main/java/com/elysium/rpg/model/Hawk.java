package com.elysium.rpg.model;

/** Musuh pagi yang cepat dan lincah. */
public final class Hawk extends Enemy {
    private static final int HP = 40;
    private static final int ATTACK = 10;
    private static final int DEFENSE = 3;
    private static final int EXP_REWARD = 22;
    private static final int GOLD_REWARD = 18;
    private static final double CRIT_CHANCE = 0.13;
    private static final double CRIT_MULTIPLIER = 1.6;

    public Hawk() {
        super("Hawk", HP, ATTACK, DEFENSE, 0, EXP_REWARD, GOLD_REWARD, "Monster");
        getCharacter().setCritChance(CRIT_CHANCE);
        getCharacter().setCritMultiplier(CRIT_MULTIPLIER);
    }

    @Override
    public String getSpecialName() {
        return "Dive - elang menyerang dari udara.";
    }

    @Override
    public String getSpriteKey() {
        return "hawk";
    }
}
