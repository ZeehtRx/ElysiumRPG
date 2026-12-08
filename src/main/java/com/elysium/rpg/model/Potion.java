package com.elysium.rpg.model;

/**
 * Item yang menyembuhkan HP saat dipakai.
 */
public final class Potion extends Item {
    private final int healAmount;

    public Potion(String name, int healAmount, int price) {
        super(name, "Memulihkan " + healAmount + " HP", price);
        this.healAmount = healAmount;
    }

    public int getHealAmount() {
        return healAmount;
    }

    @Override
    public ActionResult apply(Player player, Character target) {
        int healed = player.getCharacter().heal(healAmount);
        String message = player.getName() + " memakai " + getName()
                + ". Pulih " + healed + " HP. HP sekarang: "
                + player.getHp() + "/" + player.getMaxHp();
        return ActionResult.success(message);
    }

    @Override
    public boolean consumesTurn() {
        return true;
    }

    @Override
    public String getSpriteKey() {
        return "potion";
    }
}
