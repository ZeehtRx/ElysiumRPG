module com.elysium.rpg {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.elysium.rpg.ui to javafx.fxml;
    exports com.elysium.rpg;
}
