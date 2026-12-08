package com.elysium.rpg.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Satu sesi battle. Tidak lagi memakai Scanner; controller JavaFX yang memanggil
 * method-method ini dan menampilkan log ke TextArea.
 */
public final class Battle {
    private final Player player;
    private final Enemy enemy;
    private final ObservableList<String> log = FXCollections.observableArrayList();
    private boolean finished;
    private boolean victory;

    public Battle(Player player, Enemy enemy) {
        this.player = player;
        this.enemy = enemy;
        log.add(enemy.getName() + " (" + enemy.getType() + ") muncul!");
        log.add(enemy.getSpecialName());
    }

    public ActionResult attack() {
        if (finished) {
            return ActionResult.failure("Battle sudah selesai.");
        }

        AttackResult result = player.attack(enemy.getCharacter());
        log.add(result.describe());
        if (!enemy.isAlive()) {
            completeVictory();
        } else {
            enemyTurn();
        }
        return ActionResult.attack(result, "Serangan selesai.");
    }

    public ActionResult useSkill(int index) {
        if (finished) {
            return ActionResult.failure("Battle sudah selesai.");
        }

        ActionResult result = player.useSkill(index, enemy.getCharacter());
        log.add(result.message());
        if (!result.success()) {
            return result;
        }
        if (result.hasAttack()) {
            log.add(result.attack().describe());
        }

        if (!enemy.isAlive()) {
            completeVictory();
        } else {
            enemyTurn();
        }
        return result;
    }

    public ActionResult useItem(int index) {
        if (finished) {
            return ActionResult.failure("Battle sudah selesai.");
        }

        Itemable item = player.getInventory().get(index);
        if (item == null) {
            return ActionResult.failure("Item tidak valid.");
        }

        ActionResult result = item.apply(player, enemy.getCharacter());
        log.add(result.message());
        player.getInventory().remove(item);

        if (item.consumesTurn() && !finished) {
            enemyTurn();
        }
        return result;
    }

    public ActionResult flee() {
        if (finished) {
            return ActionResult.failure("Battle sudah selesai.");
        }
        finished = true;
        victory = false;
        log.add("Kamu kabur.");
        return ActionResult.success("Kamu kabur.");
    }

    private void enemyTurn() {
        if (finished || !enemy.isAlive()) {
            return;
        }

        AttackResult result = enemy.attack(player);
        log.add(result.describe());
        if (!player.isAlive()) {
            finished = true;
            victory = false;
            log.add("Kamu kalah...");
        }
    }

    private void completeVictory() {
        if (finished) {
            return;
        }
        finished = true;
        victory = true;
        log.add("Kamu mengalahkan " + enemy.getName() + "!");

        int expReward = enemy.getExpReward();
        int goldReward = enemy.getGoldReward();
        int levelsGained = player.gainExp(expReward);
        player.addGold(goldReward);
        log.add("Mendapat " + expReward + " EXP dan " + goldReward + " gold.");
        if (levelsGained > 0) {
            log.add("LEVEL UP! Sekarang Level " + player.getLevel());
        }
    }

    public Player getPlayer() {
        return player;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public ObservableList<String> getLog() {
        return log;
    }

    public boolean isFinished() {
        return finished;
    }

    public boolean isVictory() {
        return victory;
    }
}
