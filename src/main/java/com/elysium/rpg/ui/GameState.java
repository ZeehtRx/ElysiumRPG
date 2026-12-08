package com.elysium.rpg.ui;

import com.elysium.rpg.model.Battle;
import com.elysium.rpg.model.Player;
import com.elysium.rpg.model.TimeOfDay;

/**
 * State yang dipakai bersama oleh semua controller.
 */
public final class GameState {
    private Player player;
    private Battle battle;
    private TimeOfDay time = TimeOfDay.PAGI;

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Battle getBattle() {
        return battle;
    }

    public void setBattle(Battle battle) {
        this.battle = battle;
    }

    public boolean hasPlayer() {
        return player != null;
    }

    public boolean hasBattle() {
        return battle != null;
    }

    public TimeOfDay getTime() {
        return time;
    }

    public void setTime(TimeOfDay time) {
        this.time = time == null ? TimeOfDay.PAGI : time;
    }

    public TimeOfDay advanceTime() {
        time = time.next();
        return time;
    }
}
