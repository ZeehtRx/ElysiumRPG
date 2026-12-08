package com.elysium.rpg.model;

/**
 * Item langka yang memulihkan HP dan MP sekaligus.
 */
public final class Elixir extends Item {
    private final int healAmount;
    private final int manaAmount;

    public Elixir(String name, int healAmount, int manaAmount, int price) {
        super(name, "Memulihkan " + healAmount + " HP dan " + manaAmount + " MP", price);
        this.healAmount = healAmount;
        this.manaAmount = manaAmount;
    }

    @Override
    public ActionResult apply(Player player, Character target) {
        int healed = player.getCharacter().heal(healAmount);
        int restored = player.getCharacter().restoreMana(manaAmount);
        String message = player.getName() + " memakai " + getName()
                + ". Pulih " + healed + " HP dan " + restored + " MP.";
        return ActionResult.success(message);
    }

    @Override
    public boolean consumesTurn() {
        return true;
    }

    @Override
    public String getSpriteKey() {
        return "elixir";
    }
}
