package com.elysium.rpg.ui;

import com.elysium.rpg.gfx.ItemIconCell;
import com.elysium.rpg.model.Itemable;
import com.elysium.rpg.model.Player;
import com.elysium.rpg.model.ShopCatalog;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

/**
 * Controller untuk toko.
 */
public final class ShopController {
    private final GameState state;
    private final SceneNavigator navigator;

    @FXML
    private Label goldLabel;

    @FXML
    private Label messageLabel;

    @FXML
    private ListView<Itemable> shopList;

    public ShopController(GameState state, SceneNavigator navigator) {
        this.state = state;
        this.navigator = navigator;
    }

    @FXML
    private void initialize() {
        if (!state.hasPlayer()) {
            navigator.show("character-creation");
            return;
        }

        shopList.setItems(FXCollections.observableArrayList(ShopCatalog.items()));
        shopList.setCellFactory(list -> new ItemIconCell());
        if (!shopList.getItems().isEmpty()) {
            shopList.getSelectionModel().select(0);
        }
        messageLabel.setText("Pilih item lalu klik Beli.");
        refresh();
    }

    private void refresh() {
        goldLabel.setText("Gold: " + state.getPlayer().getGold());
    }

    @FXML
    private void onBuy() {
        Itemable item = shopList.getSelectionModel().getSelectedItem();
        if (item == null) {
            messageLabel.setText("Pilih item dulu.");
            return;
        }

        Player player = state.getPlayer();
        if (!player.spendGold(item.getPrice())) {
            messageLabel.setText("Gold tidak cukup.");
            return;
        }

        if (player.getInventory().add(item)) {
            messageLabel.setText("Membeli " + item.getName() + ".");
        } else {
            player.addGold(item.getPrice());
            messageLabel.setText("Inventory penuh!");
        }
        refresh();
    }

    @FXML
    private void onBack() {
        navigator.show("town");
    }
}
