package com.elysium.rpg.model;

/** Musuh malam yang cepat dan sering critical. */
public final class Bat extends Enemy {
    private static final int HP = 35;
    private static final int ATTACK = 8;
    private static final int DEFENSE = 3;
    private static final int EXP_REWARD = 20;
    private static final int GOLD_REWARD = 15;
    private static final double CRIT_CHANCE = 0.12;
    private static final double CRIT_MULTIPLIER = 1.6;

    public Bat() {
        super("Bat", HP, ATTACK, DEFENSE, 0, EXP_REWARD, GOLD_REWARD, "Monster");
        getCharacter().setCritChance(CRIT_CHANCE);
        getCharacter().setCritMultiplier(CRIT_MULTIPLIER);
    }

    @Override
    public String getSpecialName() {
        return "Echo - kelelawar menyerang dari atas.";
    }

    @Override
    public String getSpriteKey() {
        return "bat";
    }
}
