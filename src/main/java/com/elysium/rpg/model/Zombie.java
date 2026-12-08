package com.elysium.rpg.model;

/** Musuh malam dengan HP tebal. */
public final class Zombie extends Enemy {
    private static final int HP = 75;
    private static final int ATTACK = 13;
    private static final int DEFENSE = 7;
    private static final int EXP_REWARD = 35;
    private static final int GOLD_REWARD = 30;
    private static final double CRIT_CHANCE = 0.05;
    private static final double CRIT_MULTIPLIER = 1.4;

    public Zombie() {
        super("Zombie", HP, ATTACK, DEFENSE, 0, EXP_REWARD, GOLD_REWARD, "Monster");
        getCharacter().setCritChance(CRIT_CHANCE);
        getCharacter().setCritMultiplier(CRIT_MULTIPLIER);
    }

    @Override
    public String getSpecialName() {
        return "Rotten Skin - sulit dilukai.";
    }

    @Override
    public String getSpriteKey() {
        return "zombie";
    }
}
