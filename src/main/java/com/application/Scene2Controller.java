package com.application;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class Scene2Controller {
    
    @FXML
    Label lblName;
    
    public void displayName(String username) {
        lblName.setText("Hello: " + username);
    }
}