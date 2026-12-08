package com.elysium.rpg.model;

/**
 * Musuh paling dasar.
 */
public final class Slime extends Enemy {
    private static final int HP = 30;
    private static final int ATTACK = 5;
    private static final int DEFENSE = 2;
    private static final int MANA = 0;
    private static final int EXP_REWARD = 15;
    private static final int GOLD_REWARD = 10;
    private static final double CRIT_CHANCE = 0.03;
    private static final double CRIT_MULTIPLIER = 1.3;

    public Slime() {
        super("Slime", HP, ATTACK, DEFENSE, MANA, EXP_REWARD, GOLD_REWARD, "Monster");
        getCharacter().setCritChance(CRIT_CHANCE);
        getCharacter().setCritMultiplier(CRIT_MULTIPLIER);
    }

    @Override
    public String getSpecialName() {
        return "Lengket - slime memperlambat gerakanmu.";
    }

    @Override
    public String getSpriteKey() {
        return "slime";
    }
}
