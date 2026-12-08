package com.elysium.rpg.model;

/**
 * Boss dengan HP dan critical paling tinggi.
 */
public final class Dragon extends Enemy {
    private static final int HP = 200;
    private static final int ATTACK = 25;
    private static final int DEFENSE = 12;
    private static final int MANA = 100;
    private static final int EXP_REWARD = 150;
    private static final int GOLD_REWARD = 200;
    private static final double CRIT_CHANCE = 0.15;
    private static final double CRIT_MULTIPLIER = 2.0;

    public Dragon() {
        super("Dragon", HP, ATTACK, DEFENSE, MANA, EXP_REWARD, GOLD_REWARD, "Boss");
        getCharacter().setCritChance(CRIT_CHANCE);
        getCharacter().setCritMultiplier(CRIT_MULTIPLIER);
    }

    @Override
    public String getSpecialName() {
        return "Dragon Breath - api menyembur dari mulut naga!";
    }

    @Override
    public String getSpriteKey() {
        return "dragon";
    }
}
