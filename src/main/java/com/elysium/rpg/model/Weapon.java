package com.elysium.rpg.model;

/**
 * Item yang dipakai dengan cara dipasang sebagai senjata.
 */
public final class Weapon extends Item {
    private final int attackBonus;

    public Weapon(String name, int attackBonus, int price) {
        super(name, "Menambah " + attackBonus + " attack", price);
        this.attackBonus = attackBonus;
    }

    public int getAttackBonus() {
        return attackBonus;
    }

    @Override
    public ActionResult apply(Player player, Character target) {
        player.equipWeapon(this);
        return ActionResult.success(player.getName() + " memakai " + getName() + ".");
    }

    @Override
    public boolean consumesTurn() {
        return false;
    }

    @Override
    public String getSpriteKey() {
        String lower = getName().toLowerCase(java.util.Locale.ROOT);
        if (lower.contains("bow")) {
            return "bow";
        }
        if (lower.contains("staff")) {
            return "staff";
        }
        if (lower.contains("dagger")) {
            return "dagger";
        }
        return "weapon";
    }

    @Override
    public boolean canEquip() {
        return true;
    }

    @Override
    public String equip(Player player) {
        player.equipWeapon(this);
        return player.getName() + " memasang " + getName() + ".";
    }
}
