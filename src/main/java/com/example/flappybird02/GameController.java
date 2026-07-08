package com.example.flappybird02;
import javafx.animation.Animation;
import javafx.animation.AnimationTimer;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

import java.io.IOException;

import static com.example.flappybird02.AppConfig.WIDTH;

public class GameController {

    @FXML
    private AnchorPane pane;

    @FXML
    private ImageView bg1, bg2, bird, pipe1, pipe2;

    @FXML
    private Group groupBird;

    @FXML
    private Label lblGameOver, lblScore;

    private double offset = 0;
    private double pipe_1_x = WIDTH + Math.random() * 300;
    private double pipe_2_x = WIDTH + Math.random() * 300;
    private int score = 0;
    private double speed = 0;

    @FXML
    public void initialize() {
        pane.setOnKeyPressed(this::handleKeyPressed);
        pane.setOnKeyReleased(this::handleKeyReleased);
        pane.setFocusTraversable(true);
        Platform.runLater(() -> pane.requestFocus());

        pipe_1_x = WIDTH + Math.random() * 300;
        pipe_2_x = WIDTH + Math.random() * 300;

        lblGameOver.setVisible(false);

        Image background = new Image(getClass().getResourceAsStream("/images/background.png"));
        Image imagePipe = new Image(getClass().getResourceAsStream("/images/pipe.png"));
        bird.setImage(new Image(getClass().getResourceAsStream("/images/bird.png")));

        pipe1.setImage(imagePipe);
        pipe1.setLayoutY(Math.random() * 540);
        pipe2.setImage(imagePipe);
        pipe2.setLayoutY(Math.random() * 540);

        bg1.setImage(background);
        bg2.setImage(background);
        bg2.setLayoutX(WIDTH);

        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long l) {


                if (checkCollision() == true){
                    lblGameOver.setVisible(true);
                    return;
                }

                lblGameOver.setVisible(false);

                offset -= 1+speed; // offset = offset - 1;
                if (offset <= -WIDTH) {
                    offset = 0;
                }

                pipe_1_x -= 2+speed;
                pipe_2_x -= 2.25+speed;

                if (pipe_1_x <= -100) {
                    pipe_1_x = WIDTH + Math.random() * 300;
                    pipe1.setLayoutY(Math.random() * 540);
                    score++;
                    speed += GameSettings.getInstance().getPipeSpeed();
                }
                pipe1.setLayoutX(pipe_1_x);
                pipe1.setRotate(pipe_1_x);

                if (pipe_2_x <= -100) {
                    pipe_2_x = WIDTH + Math.random() * 300;
                    pipe2.setLayoutY(Math.random() * 540);
                    score++;
                    speed += GameSettings.getInstance().getPipeSpeed();
                }
                pipe2.setLayoutX(pipe_2_x);
                pipe2.setRotate(pipe_2_x);

                bg1.setLayoutX(offset);
                bg2.setLayoutX(offset + WIDTH);

                lblScore.setText(String.valueOf(score));
            }
        };
        timer.start();
    }
    public void handleKeyPressed(KeyEvent keyEvent) {

        if (keyEvent.getCode() == KeyCode.UP && groupBird.getLayoutY() >= -300 && checkCollision() == false) {
            groupBird.setLayoutY(groupBird.getLayoutY() - 10);
            groupBird.setRotate(-15);
        }
        if (keyEvent.getCode() == KeyCode.DOWN && groupBird.getLayoutY() <= 240 && checkCollision() == false) {
            groupBird.setLayoutY(groupBird.getLayoutY() + 10);
            groupBird.setRotate(15);
        }
    }

    public void handleKeyReleased(KeyEvent keyEvent) {
        groupBird.setRotate(0);
    }

    public boolean checkCollision() {
        if (groupBird.getBoundsInParent().intersects(pipe1.getBoundsInParent())) {
            return true;
        }
        if (groupBird.getBoundsInParent().intersects(pipe2.getBoundsInParent())) {
            return true;
        }
        return false;
    }

    public void goBack(ActionEvent actionEvent) throws IOException {
        GameApplication.setRoot("mainMenu-view");
    }
}