package com.snake.snake;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.*;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class TheGame extends Food {
    private static final BooleanProperty start = new SimpleBooleanProperty(false);
    private static final BooleanProperty death = new SimpleBooleanProperty(true);
    private Timeline timeline;
    private static Label counterLabel = new Label("Apples: 0");
    private String selected;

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
        for (int x = 0;x < 1;x++) {
            if ("Wrap Around".equals(selected)) {
                if (snakeHeadY < 0) {
                    snakeHeadY = GRID_SIZE -1;
                    break;
                } else if (snakeHeadY > (GRID_SIZE - 1)) {
                    snakeHeadY = 0;
                    break;
                } else if (snakeHeadX < 0) {
                    snakeHeadX = GRID_SIZE -1;
                    break;
                } else if (snakeHeadX > (GRID_SIZE - 1)) {
                    snakeHeadX = 0;
                    break;
                } else {
                    switch (getCurrentFacing()) {
                        case 1 -> snakeHeadY++;
                        case 2 -> snakeHeadX++;
                        case 3 -> snakeHeadY--;
                        case 4 -> snakeHeadX--;
                    }
                    break;
                }
            } else {
                switch (getCurrentFacing()) {
                    case 1 -> snakeHeadY++;
                    case 2 -> snakeHeadX++;
                    case 3 -> snakeHeadY--;
                    case 4 -> snakeHeadX--;
                }
            }
        }
        setCurrentFacing();
        resetNextFacing();
        square.setX(snakeHeadX * TILE_SIZE);
        square.setY(snakeHeadY * TILE_SIZE);
    }
    private void checkCol(Timeline timeline){
        if ("Classic".equals(selected)) {
            if (snakeHeadY < 0 || snakeHeadY > (GRID_SIZE - 1)
                    || snakeHeadX < 0 || snakeHeadX > (GRID_SIZE - 1)) {
                gameOver(timeline);
            }
        }
        if (!body.isEmpty()) {
            for (int x = 0; x < body.size(); x++) {
                int X = snakeBodyX.get(x);
                int Y = snakeBodyY.get(x);
                if (snakeHeadX == X && snakeHeadY == Y) {
                    gameOver(timeline);
                }
            }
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
                case W, UP -> setNextFacing(3);
                case S, DOWN -> setNextFacing(1);
                case A, LEFT -> setNextFacing(4);
                case D, RIGHT -> setNextFacing(2);
                case SPACE -> start.set(true);
            }
            if (start.get() && death.get()) {
                scene.setRoot(gameRoot);
                timeline.play();
                death.set(false);
            }
        });
        //Before Game
        Label startLabel = new Label("Press Space to start");
        startLabel.getStyleClass().add("startLabel");

        ComboBox<String> gameMode = new ComboBox<>();
        gameMode.getItems().addAll(
                "Classic",
                "Wrap Around"
        );
        gameMode.setValue("Classic"); // Default selection
        gameMode.getStyleClass().add("gameMode");
        gameMode.setFocusTraversable(false);
        gameMode.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> {
            selected = gameMode.getValue();
        });

        VBox preGame = new VBox();
        preGame.setAlignment(Pos.CENTER);
        preGame.setSpacing(10);
        preGame.setFillWidth(false);
        preGame.getChildren().addAll(gameMode);
        preGame.getChildren().addAll(startLabel);
        preGame.getStyleClass().add("preGame");
        preGame.setMaxWidth(Region.USE_PREF_SIZE);
        card.getChildren().addAll(preGame);

        stage.setScene(scene);
    }
}
