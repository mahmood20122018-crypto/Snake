package com.snake.snake;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.beans.property.*;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;

public class TheGame extends Player {
    private static final BooleanProperty start = new SimpleBooleanProperty(false);
    private static final BooleanProperty death = new SimpleBooleanProperty(true);
    private Timeline timeline;
    private static Label startLabel;

    private void gameOver(Timeline timeline) {
        timeline.stop();
        System.out.println("Game Over");
        System.exit(0);
    }
    private void gameTick(Timeline timeline,Rectangle square) {
        movement(square);
        checkCol(timeline);
        // Spawn/eat food
        // Update anything else
    }
    private void movement(Rectangle square){
        switch (getCurrentFacing()) {
            case 1 -> snakeY++;
            case 2 -> snakeX++;
            case 3 -> snakeY--;
            case 4 -> snakeX--;
        }
        setCurrentFacing();
        resetNextFacing();
        square.setX(snakeX * TILE_SIZE);
        square.setY(snakeY * TILE_SIZE);
    }
    private void checkCol(Timeline timeline){
        if (snakeY < 0 || snakeY > (GRID_SIZE-1)
        || snakeX < 0 || snakeX > (GRID_SIZE-1)) {
            gameOver(timeline);
        }
    }

    public void init(Stage stage, Pane root, VBox card, Pane gameRoot, Scene scene){
        scene.getStylesheets().add(
                getClass().getResource("style.css").toExternalForm()
        );
        //Player
        Rectangle square = new Rectangle(
                (scene.getWidth()- getPlayerSize()) / 2,
                (scene.getHeight()- getPlayerSize()) / 2,
                getPlayerSize(),
                getPlayerSize()
        );
        square.getStyleClass().add("snake");
        root.getChildren().add(square);
        //Timeline
        timeline = new Timeline(
                new KeyFrame(Duration.millis(150), e -> gameTick(timeline, square))
        );
        timeline.setCycleCount(Timeline.INDEFINITE);

        //Register
        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case W -> setNextFacing(3);
                case S -> setNextFacing(1);
                case A -> setNextFacing(4);
                case D -> setNextFacing(2);
                case SPACE -> start.set(true);
            }
            if (start.get() && death.get()) {
                scene.setRoot(gameRoot);
                timeline.play();
                death.set(false);
            }
        });
        //Extra
        startLabel = new Label("Press Space to start");
        startLabel.getStyleClass().add("startLabel");

        VBox preGame = new VBox();
        preGame.setAlignment(Pos.CENTER);
        preGame.setSpacing(10);
        preGame.setFillWidth(false);
        preGame.getChildren().addAll(startLabel);
        preGame.getStyleClass().add("preGame");
        preGame.setMaxWidth(Region.USE_PREF_SIZE);

        card.getChildren().addAll(preGame);
        stage.setScene(scene);
    }
}
