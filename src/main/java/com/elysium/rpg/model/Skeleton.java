package com.elysium.rpg.model;

/** Musuh malam dengan pertahanan tulang. */
public final class Skeleton extends Enemy {
    private static final int HP = 60;
    private static final int ATTACK = 12;
    private static final int DEFENSE = 6;
    private static final int EXP_REWARD = 30;
    private static final int GOLD_REWARD = 25;
    private static final double CRIT_CHANCE = 0.08;
    private static final double CRIT_MULTIPLIER = 1.5;

    public Skeleton() {
        super("Skeleton", HP, ATTACK, DEFENSE, 0, EXP_REWARD, GOLD_REWARD, "Monster");
        getCharacter().setCritChance(CRIT_CHANCE);
        getCharacter().setCritMultiplier(CRIT_MULTIPLIER);
    }

    @Override
    public String getSpecialName() {
        return "Bone Guard - tulang menyerap sebagian serangan.";
    }

    @Override
    public String getSpriteKey() {
        return "skeleton";
    }
}
