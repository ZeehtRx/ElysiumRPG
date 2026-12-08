package com.elysium.rpg.model;

/** Musuh siang yang menyamar sebagai peti harta. */
public final class Mimic extends Enemy {
    private static final int HP = 70;
    private static final int ATTACK = 16;
    private static final int DEFENSE = 6;
    private static final int EXP_REWARD = 45;
    private static final int GOLD_REWARD = 60;
    private static final double CRIT_CHANCE = 0.07;
    private static final double CRIT_MULTIPLIER = 1.5;

    public Mimic() {
        super("Mimic", HP, ATTACK, DEFENSE, 0, EXP_REWARD, GOLD_REWARD, "Monster");
        getCharacter().setCritChance(CRIT_CHANCE);
        getCharacter().setCritMultiplier(CRIT_MULTIPLIER);
    }

    @Override
    public String getSpecialName() {
        return "Ambush Chest - peti itu ternyata hidup!";
    }

    @Override
    public String getSpriteKey() {
        return "mimic";
    }
}
