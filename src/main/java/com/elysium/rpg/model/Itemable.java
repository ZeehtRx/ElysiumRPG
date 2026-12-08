package com.elysium.rpg.model;

/**
 * Kontrak umum semua item yang bisa disimpan di Inventory.
 * Method apply() dipakai supaya Battle tidak perlu instanceof lagi.
 */
public interface Itemable {

    String getName();

    String getDescription();

    int getPrice();

    /**
     * Memakai atau memakai item.
     *
     * @return hasil aksi yang bisa ditampilkan ke UI
     */
    ActionResult apply(Player player, Character target);

    /**
     * @return true kalau item ini menyebabkan giliran musuh berjalan
     */
    boolean consumesTurn();

    /**
     * @return key sprite pixel untuk item ini
     */
    default String getSpriteKey() {
        return "item";
    }

    /**
     * @return true kalau item ini bisa dipasang dari inventory
     */
    default boolean canEquip() {
        return false;
    }

    /**
     * Memasang item ke player. Default tidak melakukan apa-apa.
     *
     * @return pesan untuk ditampilkan ke UI
     */
    default String equip(Player player) {
        return getName() + " tidak bisa di-equip.";
    }

    String toString();
}
