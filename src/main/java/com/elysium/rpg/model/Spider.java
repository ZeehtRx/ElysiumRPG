package com.elysium.rpg.model;

/** Musuh sore yang memperlambat lawan dengan jaring. */
public final class Spider extends Enemy {
    private static final int HP = 45;
    private static final int ATTACK = 11;
    private static final int DEFENSE = 4;
    private static final int EXP_REWARD = 24;
    private static final int GOLD_REWARD = 20;
    private static final double CRIT_CHANCE = 0.09;
    private static final double CRIT_MULTIPLIER = 1.5;

    public Spider() {
        super("Spider", HP, ATTACK, DEFENSE, 0, EXP_REWARD, GOLD_REWARD, "Monster");
        getCharacter().setCritChance(CRIT_CHANCE);
        getCharacter().setCritMultiplier(CRIT_MULTIPLIER);
    }

    @Override
    public String getSpecialName() {
        return "Web Trap - jaring menyulitkan gerakanmu.";
    }

    @Override
    public String getSpriteKey() {
        return "spider";
    }
}
