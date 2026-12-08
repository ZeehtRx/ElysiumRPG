package com.elysium.rpg.gfx;

import com.elysium.rpg.model.Itemable;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

/**
 * ListCell item dengan ikon pixel di sisi kiri.
 */
public final class ItemIconCell extends ListCell<Itemable> {
    private final ImageView icon = new ImageView();
    private final Label label = new Label();
    private final HBox content = new HBox(8, icon, label);

    public ItemIconCell() {
        icon.setFitWidth(40);
        icon.setFitHeight(40);
        icon.setPreserveRatio(true);
        icon.setSmooth(false);
        content.setAlignment(Pos.CENTER_LEFT);
    }

    @Override
    protected void updateItem(Itemable item, boolean empty) {
        super.updateItem(item, empty);
        if (empty || item == null) {
            setGraphic(null);
            setText(null);
            return;
        }
        icon.setImage(PixelSpriteFactory.itemIcon(item));
        label.setText(item.toString());
        setGraphic(content);
        setText(null);
    }
}
