package com.example.flappybird02;

import com.example.flappybird02.GameSettings;

import javafx.event.ActionEvent;

import java.io.IOException;

public class SettingsMenuController {
    public void goBack(ActionEvent actionEvent) throws IOException {
        GameApplication.setRoot("mainMenu-view");
    }

    public void easy(ActionEvent actionEvent) {
        GameSettings.getInstance().setPipeSpeed(0.1);
    }

    public void medium(ActionEvent actionEvent) {
        GameSettings.getInstance().setPipeSpeed(0.2);
    }

    public void hard(ActionEvent actionEvent) {
        GameSettings.getInstance().setPipeSpeed(1.0);
    }
}