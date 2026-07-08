package com.example.flappybird02;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

import static com.example.flappybird02.AppConfig.HEIGHT;
import static com.example.flappybird02.AppConfig.WIDTH;

public class GameApplication extends Application {
    private static Scene scene;
    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("mainMenu-view"),WIDTH,HEIGHT);
        stage.setTitle("Asteroids");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
    private static Parent loadFXML (String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GameApplication.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }
    public static void setRoot(String fxml) throws IOException{
        scene.setRoot(loadFXML(fxml));
    }
    public static void main(String[] args) {
        launch();
    }
}