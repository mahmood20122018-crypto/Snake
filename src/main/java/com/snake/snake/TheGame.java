package com.snake.snake;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.*;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class TheGame extends Food {
    private static final BooleanProperty start = new SimpleBooleanProperty(false);
    private static final BooleanProperty death = new SimpleBooleanProperty(true);
    private Timeline timeline;
    private static Label counterLabel = new Label("Apples: 0");

    private void gameOver(Timeline timeline) {
        timeline.stop();
        System.out.println("Game Over");
        System.exit(0);
    }
    private void gameTick(Timeline timeline,Rectangle square,Pane root) {
        movement(square);
        checkCol(timeline);
        foodStats(root);
    }
    private void movement(Rectangle square){
        moveBodies();
        switch (getCurrentFacing()) {
            case 1 -> snakeHeadY++;
            case 2 -> snakeHeadX++;
            case 3 -> snakeHeadY--;
            case 4 -> snakeHeadX--;
        }
        setCurrentFacing();
        resetNextFacing();
        square.setX(snakeHeadX * TILE_SIZE);
        square.setY(snakeHeadY * TILE_SIZE);
    }
    private void checkCol(Timeline timeline){
        if (snakeHeadY < 0 || snakeHeadY > (GRID_SIZE-1)
        || snakeHeadX < 0 || snakeHeadX > (GRID_SIZE-1)) {
            gameOver(timeline);
        }
    }
    private void foodStats(Pane root) {
        foodCheck(root);
        counterLabel.setText("Apples: " + counter);
    }

    public void init(Stage stage, Pane root, VBox card, Pane gameRoot, Scene scene){
        scene.getStylesheets().add(
                getClass().getResource("style.css").toExternalForm()
        );
        //Player & Food
        Rectangle snake = new Rectangle(
                (scene.getWidth()- getPlayerSize()) / 2,
                (scene.getHeight()- getPlayerSize()) / 2,
                getPlayerSize(),
                getPlayerSize()
        );
        snake.getStyleClass().add("head");

        spawnFood();
        root.getChildren().add(snake);
        root.getChildren().add(apple);
        counterLabel.getStyleClass().add("counter");
        counterLabel.autosize();
        root.getChildren().add(counterLabel);

        //Timeline
        timeline = new Timeline(
                new KeyFrame(Duration.millis(150), e -> gameTick(timeline, snake, root))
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
        Label startLabel = new Label("Press Space to start");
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
