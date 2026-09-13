package com.snake.snake;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.*;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class TheGame extends Player {
    private final BooleanProperty start = new SimpleBooleanProperty(false);
    private final BooleanProperty death = new SimpleBooleanProperty(true);

    private void gameTick(Scene scene, Rectangle square) {
        movement(scene,square);
        // Check collisions
        // Spawn/eat food
        // Update anything else
    }
    private void movement(Scene scene, Rectangle square){
        square.xProperty().bind(
                scene.widthProperty().subtract(getPlayerSize()).divide(2).subtract(snakeX)
        );
        square.yProperty().bind(
                scene.heightProperty().subtract(getPlayerSize()).divide(2).subtract(snakeY)
        );
        switch (getCurrentFacing()) {
            case 1 -> snakeY++;
            case 2 -> snakeX++;
            case 3 -> snakeY--;
            case 4 -> snakeX--;
        }
    }

    public void init(Stage stage, Pane root, Pane preStart, Pane gameRoot, Scene scene){
        //Player
        Rectangle square = new Rectangle(
                (scene.getWidth()- getPlayerSize()) / 2,
                (scene.getHeight()- getPlayerSize()) / 2,
                getPlayerSize(),
                getPlayerSize()
        );
        square.setStyle("-fx-fill: blue;");
        root.getChildren().add(square);
        //Timeline
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.millis(100), e -> {
                    gameTick(scene, square);
                })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);

        Label startLabel = new Label("Press Space to start");
        startLabel.setPrefHeight(30);
        startLabel.setLayoutX(
                (scene.getWidth() - 110) / 2
        );
        startLabel.setLayoutY(
                (scene.getHeight() - (30 - 75)) / 2
        );

        //Register
        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case W -> setNextFacing(1);
                case S -> setNextFacing(3);
                case A -> setNextFacing(2);
                case D -> setNextFacing(4);
                case SPACE -> start.set(true);
            }
            if (start.get() && death.get()) {
                scene.setRoot(gameRoot);
                timeline.play();
                death.set(false);
            }
        });
        //Extra
        preStart.getChildren().addAll(startLabel);
        stage.setScene(scene);
    }
}
