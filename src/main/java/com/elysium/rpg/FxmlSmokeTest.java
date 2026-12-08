package com.elysium.rpg;

import com.elysium.rpg.gfx.PixelSpriteFactory;
import com.elysium.rpg.model.Bat;
import com.elysium.rpg.model.Battle;
import com.elysium.rpg.model.Dragon;
import com.elysium.rpg.model.Enemy;
import com.elysium.rpg.model.Goblin;
import com.elysium.rpg.model.Hawk;
import com.elysium.rpg.model.Itemable;
import com.elysium.rpg.model.JobType;
import com.elysium.rpg.model.Mimic;
import com.elysium.rpg.model.Orc;
import com.elysium.rpg.model.Player;
import com.elysium.rpg.model.Skeleton;
import com.elysium.rpg.model.Slime;
import com.elysium.rpg.model.Spider;
import com.elysium.rpg.model.ShopCatalog;
import com.elysium.rpg.model.Wolf;
import com.elysium.rpg.model.Wraith;
import com.elysium.rpg.model.Zombie;
import com.elysium.rpg.ui.GameState;
import com.elysium.rpg.ui.SceneNavigator;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

import java.util.List;

/**
 * Utility untuk memastikan semua FXML dan controller bisa dimuat.
 * Jalankan dengan: mvn javafx:run -DmainClass=com.elysium.rpg.FxmlSmokeTest
 */
public final class FxmlSmokeTest extends Application {

    @Override
    public void start(Stage stage) {
        GameState state = new GameState();
        state.setPlayer(new Player("Smoke", JobType.WARRIOR));
        SceneNavigator navigator = new SceneNavigator(stage, state);

        for (String view : List.of("character-creation", "town", "shop", "inventory")) {
            navigator.show(view);
            System.out.println("FXML OK: " + view);
        }

        state.setBattle(new Battle(state.getPlayer(), Enemy.generate(1)));
        navigator.show("battle");
        System.out.println("FXML OK: battle");

        for (JobType job : JobType.values()) {
            PixelSpriteFactory.heroIdleFrames(job);
            PixelSpriteFactory.heroAttackFrames(job);
            PixelSpriteFactory.heroSkillFrames(job);
            System.out.println("SPRITE OK: hero " + job.getSpriteKey());
        }

        List<Enemy> enemies = List.of(
                new Slime(), new Goblin(), new Orc(), new Dragon(),
                new Bat(), new Skeleton(), new Spider(), new Wolf(),
                new Zombie(), new Wraith(), new Hawk(), new Mimic());
        for (Enemy enemy : enemies) {
            PixelSpriteFactory.enemyIdleFrames(enemy);
            PixelSpriteFactory.enemyAttackFrames(enemy);
            System.out.println("SPRITE OK: enemy " + enemy.getSpriteKey());
        }

        for (Itemable item : ShopCatalog.items()) {
            PixelSpriteFactory.itemIcon(item);
            System.out.println("SPRITE OK: item " + item.getSpriteKey());
        }

        Platform.exit();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
