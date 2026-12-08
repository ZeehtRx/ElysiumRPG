package com.elysium.rpg.model;

/** Musuh sore/malam yang menyerang secara berkelompok. */
public final class Wolf extends Enemy {
    private static final int HP = 55;
    private static final int ATTACK = 14;
    private static final int DEFENSE = 5;
    private static final int EXP_REWARD = 28;
    private static final int GOLD_REWARD = 25;
    private static final double CRIT_CHANCE = 0.1;
    private static final double CRIT_MULTIPLIER = 1.6;

    public Wolf() {
        super("Wolf", HP, ATTACK, DEFENSE, 0, EXP_REWARD, GOLD_REWARD, "Monster");
        getCharacter().setCritChance(CRIT_CHANCE);
        getCharacter().setCritMultiplier(CRIT_MULTIPLIER);
    }

    @Override
    public String getSpecialName() {
        return "Pack Hunt - serangan gigitan cepat.";
    }

    @Override
    public String getSpriteKey() {
        return "wolf";
    }
}
