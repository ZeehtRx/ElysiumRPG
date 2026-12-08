package com.elysium.rpg.model;

/**
 * Item yang dipakai dengan cara dipasang sebagai armor.
 */
public final class Armor extends Item {
    private final int defenseBonus;

    public Armor(String name, int defenseBonus, int price) {
        super(name, "Menambah " + defenseBonus + " defense", price);
        this.defenseBonus = defenseBonus;
    }

    public int getDefenseBonus() {
        return defenseBonus;
    }

    @Override
    public ActionResult apply(Player player, Character target) {
        player.equipArmor(this);
        return ActionResult.success(player.getName() + " memakai " + getName() + ".");
    }

    @Override
    public boolean consumesTurn() {
        return false;
    }

    @Override
    public String getSpriteKey() {
        String lower = getName().toLowerCase(java.util.Locale.ROOT);
        if (lower.contains("robe")) {
            return "robe";
        }
        if (lower.contains("cloak")) {
            return "cloak";
        }
        if (lower.contains("chain")) {
            return "chain";
        }
        if (lower.contains("plate")) {
            return "plate";
        }
        return "armor";
    }

    @Override
    public boolean canEquip() {
        return true;
    }

    @Override
    public String equip(Player player) {
        player.equipArmor(this);
        return player.getName() + " memakai " + getName() + ".";
    }
}
