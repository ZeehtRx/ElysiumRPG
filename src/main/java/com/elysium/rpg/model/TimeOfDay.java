package com.elysium.rpg.model;

/**
 * Fase waktu dalam game. Tiap fase memunculkan musuh yang berbeda.
 */
public enum TimeOfDay {
    PAGI("Pagi"),
    SIANG("Siang"),
    SORE("Sore"),
    MALAM("Malam");

    private final String displayName;

    TimeOfDay(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public TimeOfDay next() {
        TimeOfDay[] values = values();
        return values[(ordinal() + 1) % values.length];
    }

    @Override
    public String toString() {
        return displayName;
    }
}
