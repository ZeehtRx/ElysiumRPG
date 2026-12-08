package com.elysium.rpg.model;

import javafx.beans.property.IntegerProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

/**
 * Base class untuk semua musuh. Enemy tetap memakai Character lewat composition,
 * sedangkan jenis-jenis musuh memakai inheritance.
 */
public abstract class Enemy {
    private static final int DRAGON_LEVEL = 5;
    private static final int ORC_LEVEL = 3;
    private static final int GOBLIN_LEVEL = 2;
    private static final double BASE_ENEMY_CRIT_CHANCE = 0.08;
    private static final double BASE_ENEMY_CRIT_MULTIPLIER = 1.5;
    private static final double DRAGON_CHANCE = 0.25;
    private static final Random RANDOM = new Random();

    private final Character character;
    private final int expReward;
    private final int goldReward;
    private final String type;

    protected Enemy(String name, int hp, int attack, int defense, int mana,
                    int expReward, int goldReward, String type) {
        this.character = new Character(name, hp, attack, defense, mana);
        this.expReward = expReward;
        this.goldReward = goldReward;
        this.type = type;
        character.setCritChance(BASE_ENEMY_CRIT_CHANCE);
        character.setCritMultiplier(BASE_ENEMY_CRIT_MULTIPLIER);
    }

    public AttackResult attack(Character target) {
        boolean critical = Math.random() < character.getCritChance();
        int raw = critical
                ? (int) (character.getAttack() * character.getCritMultiplier())
                : character.getAttack();
        int real = target.takeDamage(raw);
        return new AttackResult(character.getName(), target.getName(), real,
                critical, !target.isAlive());
    }

    /**
     * Versi untuk menyerang Player supaya armor bonus ikut terhitung.
     */
    public AttackResult attack(Player target) {
        boolean critical = Math.random() < character.getCritChance();
        int raw = critical
                ? (int) (character.getAttack() * character.getCritMultiplier())
                : character.getAttack();
        int real = target.takeDamage(raw);
        return new AttackResult(character.getName(), target.getName(), real,
                critical, !target.isAlive());
    }

    /**
     * Nama kemampuan khas. Di-override tiap subclass supaya tiap musuh punya identitas.
     */
    public String getSpecialName() {
        return "-";
    }

    /**
     * @return key sprite pixel yang dipakai UI battle
     */
    public abstract String getSpriteKey();

    /**
     * Musuh generated inherited from the old console version. Now defaults to morning.
     */
    public static Enemy generate(int playerLevel) {
        return generate(playerLevel, TimeOfDay.PAGI);
    }

    /**
     * Musuh berbeda tiap fase waktu. Level menambah varian yang lebih kuat.
     */
    public static Enemy generate(int playerLevel, TimeOfDay time) {
        TimeOfDay phase = time == null ? TimeOfDay.PAGI : time;
        if (playerLevel >= DRAGON_LEVEL && phase == TimeOfDay.MALAM
                && RANDOM.nextDouble() < DRAGON_CHANCE) {
            return new Dragon();
        }

        List<Supplier<Enemy>> pool = new ArrayList<>();
        switch (phase) {
            case PAGI -> {
                pool.add(Hawk::new);
                pool.add(Slime::new);
                if (playerLevel >= GOBLIN_LEVEL) {
                    pool.add(Goblin::new);
                }
            }
            case SIANG -> {
                pool.add(Goblin::new);
                pool.add(Mimic::new);
                if (playerLevel >= ORC_LEVEL) {
                    pool.add(Orc::new);
                }
            }
            case SORE -> {
                pool.add(Spider::new);
                pool.add(Wolf::new);
                if (playerLevel >= ORC_LEVEL) {
                    pool.add(Orc::new);
                }
            }
            case MALAM -> {
                pool.add(Bat::new);
                pool.add(Skeleton::new);
                pool.add(Zombie::new);
                if (playerLevel >= 4) {
                    pool.add(Wraith::new);
                }
            }
        }
        return pool.get(RANDOM.nextInt(pool.size())).get();
    }

    public int getExpReward() {
        return expReward;
    }

    public int getGoldReward() {
        return goldReward;
    }

    public String getType() {
        return type;
    }

    public Character getCharacter() {
        return character;
    }

    public String getName() {
        return character.getName();
    }

    public int getHp() {
        return character.getHp();
    }

    public int getMaxHp() {
        return character.getMaxHp();
    }

    public int getAttack() {
        return character.getAttack();
    }

    public int getDefense() {
        return character.getDefense();
    }

    public int getMana() {
        return character.getMana();
    }

    public int getMaxMana() {
        return character.getMaxMana();
    }

    public int getLevel() {
        return character.getLevel();
    }

    public boolean isAlive() {
        return character.isAlive();
    }

    public IntegerProperty hpProperty() {
        return character.hpProperty();
    }

    public IntegerProperty maxHpProperty() {
        return character.maxHpProperty();
    }
}
