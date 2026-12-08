package com.elysium.rpg.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.List;

/**
 * Penyimpanan item. ObservableList dipakai supaya ListView di JavaFX
 * bisa langsung mengikuti perubahan inventory.
 */
public final class Inventory {
    private static final int MAX_SLOTS = 20;

    private final ObservableList<Itemable> items = FXCollections.observableArrayList();

    public boolean add(Itemable item) {
        if (items.size() >= MAX_SLOTS) {
            return false;
        }
        return items.add(item);
    }

    public boolean remove(Itemable item) {
        return items.remove(item);
    }

    public Itemable get(int index) {
        if (index < 0 || index >= items.size()) {
            return null;
        }
        return items.get(index);
    }

    public ObservableList<Itemable> getItems() {
        return items;
    }

    public List<Itemable> getAll() {
        return new ArrayList<>(items);
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int getMaxSlots() {
        return MAX_SLOTS;
    }
}
