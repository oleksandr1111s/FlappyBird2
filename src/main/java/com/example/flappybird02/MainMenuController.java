package com.example.flappybird02;

import javafx.event.ActionEvent;

import javax.swing.tree.DefaultTreeModel;
import java.io.IOException;

public class MainMenuController {
    public void newGame(ActionEvent actionEvent) throws IOException {
        GameApplication.setRoot("game-view");
    }

    public void goSettings(ActionEvent actionEvent) throws IOException {
        GameApplication.setRoot("settingMenu");
    }
}