package com.elysium.rpg.ui;

import com.elysium.rpg.gfx.ItemIconCell;
import com.elysium.rpg.gfx.PixelSpriteFactory;
import com.elysium.rpg.model.Itemable;
import com.elysium.rpg.model.Player;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.ImageView;

/**
 * Layar inventory. Di sini item bisa di-equip atau dipakai di luar battle.
 */
public final class InventoryController {
    private final GameState state;
    private final SceneNavigator navigator;

    @FXML
    private ImageView portraitImage;

    @FXML
    private ImageView weaponIcon;

    @FXML
    private ImageView armorIcon;

    @FXML
    private Label nameLabel;

    @FXML
    private Label jobLabel;

    @FXML
    private Label goldLabel;

    @FXML
    private Label attackLabel;

    @FXML
    private Label defenseLabel;

    @FXML
    private Label weaponLabel;

    @FXML
    private Label armorLabel;

    @FXML
    private Label countLabel;

    @FXML
    private Label messageLabel;

    @FXML
    private ListView<Itemable> inventoryList;

    @FXML
    private Button equipButton;

    @FXML
    private Button useButton;

    public InventoryController(GameState state, SceneNavigator navigator) {
        this.state = state;
        this.navigator = navigator;
    }

    @FXML
    private void initialize() {
        if (!state.hasPlayer()) {
            navigator.show("character-creation");
            return;
        }

        portraitImage.setSmooth(false);
        portraitImage.setImage(PixelSpriteFactory.heroSprite(
                state.getPlayer().getJob().getType(), "idle", 0));
        weaponIcon.setSmooth(false);
        armorIcon.setSmooth(false);

        inventoryList.setItems(state.getPlayer().getInventory().getItems());
        inventoryList.setCellFactory(list -> new ItemIconCell());
        if (!inventoryList.getItems().isEmpty()) {
            inventoryList.getSelectionModel().select(0);
        }
        messageLabel.setText("Pilih item untuk di-equip atau dipakai.");
        refresh();
    }

    private void refresh() {
        Player player = state.getPlayer();
        nameLabel.setText(player.getName() + "  Lv." + player.getLevel());
        jobLabel.setText(player.getJob().getDisplayName());
        goldLabel.setText("Gold  " + player.getGold());
        attackLabel.setText("ATK  " + player.getAttack() + " (+" + player.getWeaponBonus() + ")");
        defenseLabel.setText("DEF  " + player.getDefense() + " (+" + player.getArmorBonus() + ")");
        weaponLabel.setText(player.getEquippedWeapon() == null
                ? "Weapon: -" : "Weapon: " + player.getEquippedWeapon().getName());
        armorLabel.setText(player.getEquippedArmor() == null
                ? "Armor: -" : "Armor: " + player.getEquippedArmor().getName());
        weaponIcon.setImage(player.getEquippedWeapon() == null
                ? null : PixelSpriteFactory.itemIcon(player.getEquippedWeapon()));
        armorIcon.setImage(player.getEquippedArmor() == null
                ? null : PixelSpriteFactory.itemIcon(player.getEquippedArmor()));
        countLabel.setText("Slot  " + player.getInventory().size()
                + " / " + player.getInventory().getMaxSlots());
    }

    @FXML
    private void onEquip() {
        Itemable item = inventoryList.getSelectionModel().getSelectedItem();
        if (item == null) {
            messageLabel.setText("Pilih item dulu.");
            return;
        }
        messageLabel.setText(item.equip(state.getPlayer()));
        refresh();
    }

    @FXML
    private void onUse() {
        Itemable item = inventoryList.getSelectionModel().getSelectedItem();
        if (item == null) {
            messageLabel.setText("Pilih item dulu.");
            return;
        }
        if (item.canEquip()) {
            messageLabel.setText("Senjata/armor harus di-equip, bukan dipakai.");
            return;
        }

        Player player = state.getPlayer();
        messageLabel.setText(item.apply(player, player.getCharacter()).message());
        player.getInventory().remove(item);
        refresh();
    }

    @FXML
    private void onBack() {
        navigator.show("town");
    }
}
