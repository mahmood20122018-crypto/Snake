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
    private final BooleanProperty death = new SimpleBooleanProperty(false);

    private void gameTick(Scene scene, Rectangle square) {
        movement(scene,square);
        System.out.println("Start: "+start.get());
        // Check collisions
        // Spawn/eat food
        // Update anything else
    }
    private void movement(Scene scene, Rectangle square){
        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case W -> setFacing(0);
                case S -> setFacing(1);
                case A -> setFacing(2);
                case D -> setFacing(3);
                case SPACE -> start.set(true);
            }
            System.out.println("Start: "+start.get());
        });
        square.xProperty().bind(
                scene.widthProperty().subtract(getPlayerSize()).divide(2).subtract(offsetXProperty())
        );
        square.yProperty().bind(
                scene.heightProperty().subtract(getPlayerSize()).divide(2).subtract(offsetYProperty())
        );
        switch (getFacing()) {
            case 0 -> setOffsetY(5);
            case 1 -> setOffsetX(5);
            case 2 -> setOffsetY(-5);
            case 3 -> setOffsetX(-5);
            default -> throw  new IllegalStateException("Unexpected value: " + getFacing());
        }
    }
    public void init(Stage stage, Pane root, Pane preStart, Scene scene){
        Rectangle square = new Rectangle(
                (scene.getWidth()- getPlayerSize()) / 2,
                (scene.getHeight()- getPlayerSize()) / 2,
                getPlayerSize(),
                getPlayerSize()
        );
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.millis(100), e -> {
                    gameTick(scene, square);
                })
        );

        timeline.setCycleCount(Timeline.INDEFINITE);
        square.setStyle("-fx-fill: blue;");
        root.getChildren().add(square);
        Label startLabel = new Label("Press Space to start");
        startLabel.setPrefHeight(30);
        startLabel.setLayoutX(
                (scene.getWidth() - 110) / 2
        );
        startLabel.setLayoutY(
                (scene.getHeight() - (30 - 75)) / 2
        );
        System.out.println("Width: "+startLabel.getWidth());
        System.out.println("Height: "+startLabel.getHeight());
        preStart.getChildren().addAll(startLabel);
        if (start.get()) {
            System.out.println("Start: "+start.get());
            scene.setRoot(root);
            timeline.play();
        }
        stage.setScene(scene);
    }
}
