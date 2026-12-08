package com.elysium.rpg;

import com.elysium.rpg.ui.GameState;
import com.elysium.rpg.ui.SceneNavigator;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Entry point GUI. JavaFX mengharuskan aplikasi extends Application.
 */
public final class RpgApplication extends Application {

    @Override
    public void start(Stage stage) {
        GameState state = new GameState();
        SceneNavigator navigator = new SceneNavigator(stage, state);

        stage.setTitle("Elysium RPG");
        navigator.show("character-creation");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
