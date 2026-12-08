package com.elysium.rpg.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;

import java.util.List;

/**
 * Player memakai composition: Character disimpan sebagai field, bukan di-extends.
 */
public final class Player {
    private static final int STARTING_GOLD = 100;
    private static final int EXP_PER_LEVEL_BASE = 50;
    private static final int LEVEL_UP_HP_BONUS = 20;
    private static final int LEVEL_UP_ATK_BONUS = 5;
    private static final int LEVEL_UP_DEF_BONUS = 3;
    private static final int LEVEL_UP_MANA_BONUS = 10;
    private static final double CRIT_PER_ATTACK_POINT = 0.002;

    private final Character character;
    private final Job job;
    private final Inventory inventory;
    private final IntegerProperty exp = new SimpleIntegerProperty(this, "exp");
    private final IntegerProperty gold = new SimpleIntegerProperty(this, "gold", STARTING_GOLD);
    private final ObjectProperty<Weapon> equippedWeapon =
            new SimpleObjectProperty<>(this, "equippedWeapon");
    private final ObjectProperty<Armor> equippedArmor =
            new SimpleObjectProperty<>(this, "equippedArmor");

    public Player(String name, JobType jobType) {
        this.character = new Character(name,
                jobType.getBaseHp(),
                jobType.getBaseAttack(),
                jobType.getBaseDefense(),
                jobType.getBaseMana());
        this.job = new Job(jobType);
        this.inventory = new Inventory();
        character.setCritChance(Character.BASE_CRIT_CHANCE
                + jobType.getBaseAttack() * CRIT_PER_ATTACK_POINT);
        character.setCritMultiplier(Character.BASE_CRIT_MULTIPLIER);
    }

    public AttackResult attack(Character target) {
        int totalAttack = character.getAttack() + getWeaponBonus();
        boolean critical = Math.random() < character.getCritChance();
        int raw = critical ? (int) (totalAttack * character.getCritMultiplier()) : totalAttack;
        int real = target.takeDamage(raw);
        return new AttackResult(character.getName(), target.getName(), real,
                critical, !target.isAlive());
    }

    public ActionResult useSkill(int index, Character target) {
        List<Skill> skills = job.getSkills();
        if (index < 0 || index >= skills.size()) {
            return ActionResult.failure("Skill tidak valid.");
        }

        Skill skill = skills.get(index);
        if (!character.spendMana(skill.getManaCost())) {
            return ActionResult.failure("Mana tidak cukup!");
        }

        String header = character.getName() + " menggunakan " + skill.getName() + "!";
        if (skill.isHealing()) {
            int healed = character.heal(skill.getHealAmount());
            return ActionResult.success(header + " Pulih " + healed + " HP.");
        }

        int baseDmg = character.getAttack() + getWeaponBonus();
        boolean critical = Math.random() < character.getCritChance();
        double multiplier = skill.getDamageMultiplier()
                * (critical ? character.getCritMultiplier() : 1.0);
        int raw = (int) (baseDmg * multiplier);
        int real = target.takeDamage(raw);
        AttackResult attackResult = new AttackResult(character.getName(), target.getName(),
                real, critical, !target.isAlive());
        return ActionResult.attack(attackResult,
                header + (critical ? " CRITICAL HIT!" : ""));
    }

    /**
     * @return jumlah level yang naik
     */
    public int gainExp(int amount) {
        if (amount <= 0) {
            return 0;
        }
        exp.set(exp.get() + amount);
        int levelsGained = 0;
        int need = character.getLevel() * EXP_PER_LEVEL_BASE;
        while (exp.get() >= need) {
            exp.set(exp.get() - need);
            levelUp();
            levelsGained++;
            need = character.getLevel() * EXP_PER_LEVEL_BASE;
        }
        return levelsGained;
    }

    public void addGold(int amount) {
        if (amount > 0) {
            gold.set(gold.get() + amount);
        }
    }

    public boolean spendGold(int amount) {
        if (amount < 0 || amount > gold.get()) {
            return false;
        }
        gold.set(gold.get() - amount);
        return true;
    }

    public void equipWeapon(Weapon weapon) {
        equippedWeapon.set(weapon);
    }

    public void equipArmor(Armor armor) {
        equippedArmor.set(armor);
    }

    public int getWeaponBonus() {
        Weapon weapon = equippedWeapon.get();
        return weapon == null ? 0 : weapon.getAttackBonus();
    }

    public int getArmorBonus() {
        Armor armor = equippedArmor.get();
        return armor == null ? 0 : armor.getDefenseBonus();
    }

    /**
     * Armor dikurangi dulu sebelum defense Character dipakai.
     *
     * @return damage nyata yang masuk ke HP
     */
    public int takeDamage(int rawDamage) {
        return character.takeDamage(rawDamage - getArmorBonus());
    }

    private void levelUp() {
        character.levelUp(LEVEL_UP_HP_BONUS, LEVEL_UP_ATK_BONUS,
                LEVEL_UP_DEF_BONUS, LEVEL_UP_MANA_BONUS);
    }

    public Character getCharacter() {
        return character;
    }

    public Job getJob() {
        return job;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public int getExp() {
        return exp.get();
    }

    public int getGold() {
        return gold.get();
    }

    public Weapon getEquippedWeapon() {
        return equippedWeapon.get();
    }

    public Armor getEquippedArmor() {
        return equippedArmor.get();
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

    public IntegerProperty expProperty() {
        return exp;
    }

    public IntegerProperty goldProperty() {
        return gold;
    }

    public ObjectProperty<Weapon> equippedWeaponProperty() {
        return equippedWeapon;
    }

    public ObjectProperty<Armor> equippedArmorProperty() {
        return equippedArmor;
    }

    public IntegerProperty hpProperty() {
        return character.hpProperty();
    }

    public IntegerProperty maxHpProperty() {
        return character.maxHpProperty();
    }

    public IntegerProperty attackProperty() {
        return character.attackProperty();
    }

    public IntegerProperty defenseProperty() {
        return character.defenseProperty();
    }

    public IntegerProperty manaProperty() {
        return character.manaProperty();
    }

    public IntegerProperty maxManaProperty() {
        return character.maxManaProperty();
    }

    public IntegerProperty levelProperty() {
        return character.levelProperty();
    }
}
