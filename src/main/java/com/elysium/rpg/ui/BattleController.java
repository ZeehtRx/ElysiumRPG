package com.elysium.rpg.ui;

import com.elysium.rpg.gfx.ItemIconCell;
import com.elysium.rpg.gfx.PixelSpriteFactory;
import com.elysium.rpg.gfx.SpriteAnimator;
import com.elysium.rpg.model.ActionResult;
import com.elysium.rpg.model.Battle;
import com.elysium.rpg.model.Enemy;
import com.elysium.rpg.model.Itemable;
import com.elysium.rpg.model.JobType;
import com.elysium.rpg.model.Player;
import com.elysium.rpg.model.Skill;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.ParallelTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.geometry.Bounds;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.util.Duration;
import javafx.util.StringConverter;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

/**
 * Controller untuk layar pertarungan dengan sprite pixel dan animasi per-frame.
 * Logika Battle tetap dipanggil dari sini; animasi hanya mengatur waktunya.
 */
public final class BattleController {
    private static final int IMPACT_FRAME = 2;
    private static final double ACTION_FPS = 12;
    private static final double IDLE_FPS = 6;

    private final GameState state;
    private final SceneNavigator navigator;

    private SpriteAnimator heroIdle;
    private SpriteAnimator enemyIdle;
    private boolean animating;
    private boolean pendingEnemyRetaliation;

    @FXML
    private Label playerNameLabel;

    @FXML
    private Label playerHpLabel;

    @FXML
    private Label playerMpLabel;

    @FXML
    private ProgressBar playerHpBar;

    @FXML
    private ProgressBar playerMpBar;

    @FXML
    private Label enemyNameLabel;

    @FXML
    private Label enemyTypeLabel;

    @FXML
    private Label enemyHpLabel;

    @FXML
    private ProgressBar enemyHpBar;

    @FXML
    private TextArea logArea;

    @FXML
    private ComboBox<Skill> skillCombo;

    @FXML
    private ListView<Itemable> inventoryList;

    @FXML
    private Button attackButton;

    @FXML
    private Button skillButton;

    @FXML
    private Button itemButton;

    @FXML
    private Button fleeButton;

    @FXML
    private Button backButton;

    @FXML
    private StackPane battleStage;

    @FXML
    private ImageView battleBackgroundImage;

    @FXML
    private ImageView heroImage;

    @FXML
    private ImageView enemyImage;

    @FXML
    private ImageView effectImage;

    public BattleController(GameState state, SceneNavigator navigator) {
        this.state = state;
        this.navigator = navigator;
    }

    @FXML
    private void initialize() {
        if (!state.hasBattle()) {
            navigator.show("town");
            return;
        }

        Player player = state.getBattle().getPlayer();
        Enemy enemy = state.getBattle().getEnemy();
        JobType job = player.getJob().getType();

        battleBackgroundImage.setSmooth(false);
        battleBackgroundImage.setImage(PixelSpriteFactory.battleBackground(960, 640));
        heroImage.setSmooth(false);
        enemyImage.setSmooth(false);
        effectImage.setSmooth(false);

        heroIdle = new SpriteAnimator(PixelSpriteFactory.heroIdleFrames(job), IDLE_FPS, true);
        enemyIdle = new SpriteAnimator(PixelSpriteFactory.enemyIdleFrames(enemy), IDLE_FPS, true);
        heroIdle.play(heroImage);
        enemyIdle.play(enemyImage);

        skillCombo.setItems(FXCollections.observableArrayList(player.getJob().getSkills()));
        skillCombo.setConverter(new StringConverter<>() {
            @Override
            public String toString(Skill skill) {
                return skill == null ? "" : skill.toString();
            }

            @Override
            public Skill fromString(String text) {
                return null;
            }
        });
        if (!skillCombo.getItems().isEmpty()) {
            skillCombo.getSelectionModel().select(0);
        }

        inventoryList.setItems(player.getInventory().getItems());
        inventoryList.setCellFactory(list -> new ItemIconCell());
        if (!inventoryList.getItems().isEmpty()) {
            inventoryList.getSelectionModel().select(0);
        }

        refresh();
    }

    private void refresh() {
        Battle battle = state.getBattle();
        Player player = battle.getPlayer();
        Enemy enemy = battle.getEnemy();

        playerNameLabel.setText(player.getName() + "  Lv." + player.getLevel());
        playerHpLabel.setText("HP  " + player.getHp() + " / " + player.getMaxHp());
        playerMpLabel.setText("MP  " + player.getMana() + " / " + player.getMaxMana());
        configureBar(playerHpBar, player.getHp(), player.getMaxHp());
        configureBar(playerMpBar, player.getMana(), player.getMaxMana());

        enemyNameLabel.setText(enemy.getName());
        enemyTypeLabel.setText(enemy.getType() + "  |  " + enemy.getSpecialName());
        enemyHpLabel.setText("HP  " + enemy.getHp() + " / " + enemy.getMaxHp());
        configureBar(enemyHpBar, enemy.getHp(), enemy.getMaxHp());

        logArea.setText(String.join("\n", battle.getLog()));
        logArea.positionCaret(logArea.getLength());
        setControlsDisabled(animating);
    }

    private void configureBar(ProgressBar bar, int current, int max) {
        bar.setProgress(max <= 0 ? 0 : current / (double) max);
    }

    private void setControlsDisabled(boolean busy) {
        boolean done = state.getBattle().isFinished();
        attackButton.setDisable(busy || done);
        skillButton.setDisable(busy || done);
        itemButton.setDisable(busy || done);
        fleeButton.setDisable(busy || done);
        backButton.setDisable(busy || !done);
    }

    @FXML
    private void onAttack() {
        if (animating || state.getBattle().isFinished()) {
            return;
        }
        JobType job = state.getBattle().getPlayer().getJob().getType();
        playHeroAction(PixelSpriteFactory.heroAttackFrames(job), null, false,
                () -> state.getBattle().attack());
    }

    @FXML
    private void onUseSkill() {
        if (animating || state.getBattle().isFinished()) {
            return;
        }
        int index = skillCombo.getSelectionModel().getSelectedIndex();
        Skill skill = skillCombo.getSelectionModel().getSelectedItem();
        if (index < 0 || skill == null) {
            return;
        }

        String effectKind = skillEffectKind(skill);
        boolean effectOnHero = "heal".equals(effectKind);
        JobType job = state.getBattle().getPlayer().getJob().getType();
        playHeroAction(PixelSpriteFactory.heroSkillFrames(job), effectKind, effectOnHero,
                () -> state.getBattle().useSkill(index));
    }

    @FXML
    private void onUseItem() {
        if (animating || state.getBattle().isFinished()) {
            return;
        }
        int index = inventoryList.getSelectionModel().getSelectedIndex();
        Itemable item = inventoryList.getSelectionModel().getSelectedItem();
        if (index < 0 || item == null) {
            return;
        }

        boolean potion = "potion".equals(item.getSpriteKey());
        JobType job = state.getBattle().getPlayer().getJob().getType();
        playHeroAction(PixelSpriteFactory.heroAttackFrames(job),
                potion ? "heal" : "impact", potion,
                () -> state.getBattle().useItem(index));
    }

    @FXML
    private void onFlee() {
        if (animating || state.getBattle().isFinished()) {
            return;
        }
        state.getBattle().flee();
        refresh();
    }

    @FXML
    private void onBack() {
        stopAnimations();
        state.setBattle(null);
        navigator.show("town");
    }

    private void playHeroAction(List<Image> frames, String effectKind, boolean effectOnHero,
                                Supplier<ActionResult> action) {
        animating = true;
        pendingEnemyRetaliation = false;
        setControlsDisabled(true);
        heroIdle.stop();
        effectImage.setVisible(false);

        SpriteAnimator animator = new SpriteAnimator(frames, ACTION_FPS, false);
        AtomicReference<ActionResult> resultRef = new AtomicReference<>();
        animator.setFrameCallback(IMPACT_FRAME, () -> {
            int enemyHpBefore = state.getBattle().getEnemy().getHp();
            int playerHpBefore = state.getBattle().getPlayer().getHp();
            resultRef.set(action.get());
            showDamageFromDiffs(enemyHpBefore, playerHpBefore, resultRef.get());
            if (effectKind != null) {
                playEffect(effectKind, effectOnHero);
            }
            refresh();
        });
        animator.setOnFinished(this::playEnemyRetaliationIfNeeded);
        animator.play(heroImage);
    }

    private void playEnemyRetaliationIfNeeded() {
        if (!pendingEnemyRetaliation || state.getBattle().isFinished()) {
            finishAction();
            return;
        }

        enemyIdle.stop();
        SpriteAnimator animator = new SpriteAnimator(
                PixelSpriteFactory.enemyAttackFrames(state.getBattle().getEnemy()), ACTION_FPS, false);
        animator.setOnFinished(this::finishAction);
        animator.play(enemyImage);
    }

    private void finishAction() {
        pendingEnemyRetaliation = false;
        animating = false;
        refresh();
        if (!state.getBattle().isFinished()) {
            heroIdle.play(heroImage);
            enemyIdle.play(enemyImage);
        }
    }

    private void showDamageFromDiffs(int enemyHpBefore, int playerHpBefore, ActionResult result) {
        Battle battle = state.getBattle();
        int enemyDamage = enemyHpBefore - battle.getEnemy().getHp();
        int playerDamage = playerHpBefore - battle.getPlayer().getHp();
        boolean critical = result != null && result.hasAttack() && result.attack().critical();

        if (enemyDamage > 0) {
            showDamage(enemyDamage, enemyImage, false, critical);
            flash(enemyImage);
        }
        if (playerDamage > 0) {
            showDamage(playerDamage, heroImage, true, false);
            flash(heroImage);
            pendingEnemyRetaliation = !battle.isFinished();
        }
        if (!battle.getEnemy().isAlive()) {
            fadeOut(enemyImage);
        }
        if (!battle.getPlayer().isAlive()) {
            fadeOut(heroImage);
        }
    }

    private void playEffect(String kind, boolean onHero) {
        effectImage.setVisible(true);
        effectImage.setOpacity(1);
        effectImage.setTranslateX(onHero ? -70 : 70);
        SpriteAnimator animator = new SpriteAnimator(PixelSpriteFactory.effectFrames(kind), ACTION_FPS, false);
        animator.setOnFinished(() -> effectImage.setVisible(false));
        animator.play(effectImage);
    }

    private void showDamage(int damage, ImageView anchor, boolean onHero, boolean critical) {
        Text text = new Text(critical ? "CRIT " + damage : "-" + damage);
        String color = onHero ? "#ff6b6b" : critical ? "#ffd54f" : "#ffffff";
        int size = critical ? 20 : 16;
        text.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: " + size
                + "px; -fx-font-weight: bold; -fx-fill: " + color + ";");

        Bounds anchorBounds = anchor.localToScene(anchor.getBoundsInLocal());
        Bounds stageBounds = battleStage.localToScene(battleStage.getBoundsInLocal());
        text.setLayoutX(anchorBounds.getMinX() - stageBounds.getMinX()
                + anchorBounds.getWidth() / 2 - 18);
        text.setLayoutY(anchorBounds.getMinY() - stageBounds.getMinY());
        battleStage.getChildren().add(text);

        TranslateTransition move = new TranslateTransition(Duration.millis(650), text);
        move.setFromY(0);
        move.setToY(-40);
        FadeTransition fade = new FadeTransition(Duration.millis(650), text);
        fade.setFromValue(1);
        fade.setToValue(0);
        ParallelTransition transition = new ParallelTransition(move, fade);
        transition.setOnFinished(event -> battleStage.getChildren().remove(text));
        transition.play();
    }

    private void flash(ImageView view) {
        ColorAdjust white = new ColorAdjust();
        white.setBrightness(0.75);
        view.setEffect(white);

        Timeline clear = new Timeline(new KeyFrame(Duration.millis(100), event -> view.setEffect(null)));
        clear.play();

        double startX = view.getTranslateX();
        TranslateTransition shake = new TranslateTransition(Duration.millis(100), view);
        shake.setFromX(startX);
        shake.setToX(startX + 5);
        shake.setAutoReverse(true);
        shake.setCycleCount(2);
        shake.setOnFinished(event -> view.setTranslateX(startX));
        shake.play();
    }

    private void fadeOut(ImageView view) {
        FadeTransition fade = new FadeTransition(Duration.millis(450), view);
        fade.setToValue(0.15);
        fade.play();
    }

    private String skillEffectKind(Skill skill) {
        if (skill.isHealing()) {
            return "heal";
        }
        String name = skill.getName().toLowerCase(java.util.Locale.ROOT);
        if (name.contains("fire")) {
            return "fire";
        }
        if (name.contains("ice") || name.contains("frost")) {
            return "ice";
        }
        if (name.contains("backstab") || name.contains("poison")) {
            return "impact";
        }
        return "slash";
    }

    private void stopAnimations() {
        if (heroIdle != null) {
            heroIdle.stop();
        }
        if (enemyIdle != null) {
            enemyIdle.stop();
        }
    }
}
