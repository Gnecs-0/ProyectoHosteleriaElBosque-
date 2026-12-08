package cl.duoc.hosteleria.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HosteleriaController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
