package com.elysium.rpg.model;

/**
 * Musuh kuat dengan defense tinggi.
 */
public final class Orc extends Enemy {
    private static final int HP = 80;
    private static final int ATTACK = 15;
    private static final int DEFENSE = 8;
    private static final int MANA = 0;
    private static final int EXP_REWARD = 40;
    private static final int GOLD_REWARD = 35;
    private static final double CRIT_CHANCE = 0.06;
    private static final double CRIT_MULTIPLIER = 1.4;

    public Orc() {
        super("Orc", HP, ATTACK, DEFENSE, MANA, EXP_REWARD, GOLD_REWARD, "Monster");
        getCharacter().setCritChance(CRIT_CHANCE);
        getCharacter().setCritMultiplier(CRIT_MULTIPLIER);
    }

    @Override
    public String getSpecialName() {
        return "War Cry - orc meraung sebelum menyerang.";
    }

    @Override
    public String getSpriteKey() {
        return "orc";
    }
}
