package com.elysium.rpg.ui;

import com.elysium.rpg.gfx.PixelSpriteFactory;
import com.elysium.rpg.model.Battle;
import com.elysium.rpg.model.Enemy;
import com.elysium.rpg.model.Player;
import com.elysium.rpg.model.TimeOfDay;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;

/**
 * Controller untuk menu kota.
 */
public final class TownController {
    private static final int REST_RECOVERY_DIVISOR = 5;

    private final GameState state;
    private final SceneNavigator navigator;

    @FXML
    private Label nameLabel;

    @FXML
    private Label levelLabel;

    @FXML
    private Label hpLabel;

    @FXML
    private Label mpLabel;

    @FXML
    private Label goldLabel;

    @FXML
    private Label timeLabel;

    @FXML
    private Label messageLabel;

    @FXML
    private ProgressBar hpBar;

    @FXML
    private ProgressBar mpBar;

    @FXML
    private ImageView townBackgroundImage;

    @FXML
    private ImageView townHeroImage;

    public TownController(GameState state, SceneNavigator navigator) {
        this.state = state;
        this.navigator = navigator;
    }

    @FXML
    private void initialize() {
        if (!state.hasPlayer()) {
            navigator.show("character-creation");
            return;
        }
        townBackgroundImage.setSmooth(false);
        townBackgroundImage.setImage(PixelSpriteFactory.townBackground(960, 640));
        townHeroImage.setSmooth(false);
        townHeroImage.setImage(PixelSpriteFactory.heroSprite(
                state.getPlayer().getJob().getType(), "idle", 0));
        refresh();
    }

    private void refresh() {
        Player player = state.getPlayer();
        nameLabel.setText(player.getName() + " the " + player.getJob().getDisplayName());
        levelLabel.setText("Level " + player.getLevel() + "  (EXP " + player.getExp() + ")");
        hpLabel.setText("HP  " + player.getHp() + " / " + player.getMaxHp());
        mpLabel.setText("MP  " + player.getMana() + " / " + player.getMaxMana());
        goldLabel.setText("Gold  " + player.getGold());
        timeLabel.setText("Waktu  " + state.getTime().getDisplayName());
        configureBar(hpBar, player.getHp(), player.getMaxHp());
        configureBar(mpBar, player.getMana(), player.getMaxMana());
    }

    private void configureBar(ProgressBar bar, int current, int max) {
        bar.setProgress(max <= 0 ? 0 : current / (double) max);
    }

    @FXML
    private void onFight() {
        Player player = state.getPlayer();
        Enemy enemy = Enemy.generate(player.getLevel(), state.getTime());
        state.setBattle(new Battle(player, enemy));
        navigator.show("battle");
    }

    @FXML
    private void onInventory() {
        navigator.show("inventory");
    }

    @FXML
    private void onRest() {
        Player player = state.getPlayer();
        TimeOfDay next = state.advanceTime();
        int healed = player.getCharacter().heal(player.getMaxHp() / REST_RECOVERY_DIVISOR);
        int restored = player.getCharacter().restoreMana(
                player.getMaxMana() / REST_RECOVERY_DIVISOR);
        messageLabel.setText("Istirahat selesai. Sekarang " + next.getDisplayName()
                + ". Pulih " + healed + " HP dan " + restored + " MP.");
        refresh();
    }

    @FXML
    private void onShop() {
        navigator.show("shop");
    }

    @FXML
    private void onExit() {
        Platform.exit();
    }
}
