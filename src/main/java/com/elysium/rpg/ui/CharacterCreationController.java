package com.elysium.rpg.ui;

import com.elysium.rpg.gfx.PixelSpriteFactory;
import com.elysium.rpg.model.JobType;
import com.elysium.rpg.model.Player;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.util.StringConverter;

/**
 * Controller untuk layar pembuatan karakter.
 */
public final class CharacterCreationController {
    private final GameState state;
    private final SceneNavigator navigator;

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<JobType> jobCombo;

    @FXML
    private Label previewLabel;

    @FXML
    private ImageView portraitImage;

    public CharacterCreationController(GameState state, SceneNavigator navigator) {
        this.state = state;
        this.navigator = navigator;
    }

    @FXML
    private void initialize() {
        jobCombo.getItems().setAll(JobType.values());
        jobCombo.setConverter(new StringConverter<>() {
            @Override
            public String toString(JobType job) {
                return job == null ? "" : job.getDisplayName();
            }

            @Override
            public JobType fromString(String text) {
                return null;
            }
        });
        jobCombo.getSelectionModel().select(JobType.WARRIOR);
        jobCombo.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> updatePreview());
        updatePreview();
    }

    private void updatePreview() {
        JobType job = jobCombo.getValue();
        if (job == null) {
            previewLabel.setText("");
            portraitImage.setImage(null);
            return;
        }
        portraitImage.setSmooth(false);
        portraitImage.setImage(PixelSpriteFactory.heroSprite(job, "idle", 0));
        previewLabel.setText(job.getDisplayName()
                + " | HP " + job.getBaseHp()
                + " | ATK " + job.getBaseAttack()
                + " | DEF " + job.getBaseDefense()
                + " | MP " + job.getBaseMana());
    }

    @FXML
    private void onStart() {
        String name = nameField.getText() == null ? "" : nameField.getText().trim();
        if (name.isEmpty()) {
            name = "Hero";
        }
        JobType job = jobCombo.getValue();
        if (job == null) {
            job = JobType.WARRIOR;
        }

        state.setPlayer(new Player(name, job));
        state.setBattle(null);
        navigator.show("town");
    }
}
