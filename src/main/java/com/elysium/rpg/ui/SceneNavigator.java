package com.elysium.rpg.ui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.lang.reflect.Constructor;

/**
 * Mengambil controller dari FXML dan mengganti root scene.
 */
public final class SceneNavigator {
    private static final String VIEW_PATH = "/com/elysium/rpg/views/";
    private static final String STYLE_PATH = "/com/elysium/rpg/css/rpg.css";
    private static final double WIDTH = 960;
    private static final double HEIGHT = 640;

    private final Stage stage;
    private final GameState state;

    public SceneNavigator(Stage stage, GameState state) {
        this.stage = stage;
        this.state = state;
    }

    public void show(String view) {
        try {
            Parent root = load(view);
            if (stage.getScene() == null) {
                Scene scene = new Scene(root, WIDTH, HEIGHT);
                scene.getStylesheets().add(getClass().getResource(STYLE_PATH).toExternalForm());
                stage.setScene(scene);
            } else {
                stage.getScene().setRoot(root);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Gagal memuat view: " + view, e);
        }
    }

    private Parent load(String view) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(VIEW_PATH + view + ".fxml"));
        loader.setControllerFactory(this::createController);
        return loader.load();
    }

    private Object createController(Class<?> controllerType) {
        try {
            Constructor<?> constructor =
                    controllerType.getConstructor(GameState.class, SceneNavigator.class);
            return constructor.newInstance(state, this);
        } catch (NoSuchMethodException e) {
            try {
                return controllerType.getDeclaredConstructor().newInstance();
            } catch (ReflectiveOperationException fallbackError) {
                throw new IllegalStateException(
                        "Controller tidak bisa dibuat: " + controllerType.getName(), fallbackError);
            }
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(
                    "Controller tidak bisa dibuat: " + controllerType.getName(), e);
        }
    }
}
