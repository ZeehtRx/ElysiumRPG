package com.elysium.rpg.model;

/**
 * Item yang mengembalikan MP.
 */
public final class Ether extends Item {
    private final int manaAmount;

    public Ether(String name, int manaAmount, int price) {
        super(name, "Memulihkan " + manaAmount + " MP", price);
        this.manaAmount = manaAmount;
    }

    public int getManaAmount() {
        return manaAmount;
    }

    @Override
    public ActionResult apply(Player player, Character target) {
        int restored = player.getCharacter().restoreMana(manaAmount);
        String message = player.getName() + " memakai " + getName()
                + ". Pulih " + restored + " MP. MP sekarang: "
                + player.getMana() + "/" + player.getMaxMana();
        return ActionResult.success(message);
    }

    @Override
    public boolean consumesTurn() {
        return true;
    }

    @Override
    public String getSpriteKey() {
        return "ether";
    }
}
