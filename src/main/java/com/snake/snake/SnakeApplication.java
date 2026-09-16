package com.snake.snake;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class SnakeApplication extends Application {
    public static int screenSize= 500;
    @Override
    public void start(Stage stage) {
        Pane root = new Pane();

        VBox card = new VBox();
        card.setAlignment(Pos.CENTER);
        card.setSpacing(10);
        card.getStyleClass().add("card");
        card.setMaxWidth(Double.MAX_VALUE);

        Pane gameRoot = new Pane(root);
        Scene scene = new Scene(card, screenSize, screenSize);
        stage.resizableProperty().setValue(false);
        stage.setScene(scene);
        stage.setTitle("Snake");
        TheGame game = new TheGame();
        game.init(stage,root,card,gameRoot,scene);
        stage.show();
    }
}
/*
 * TODO:
 *  - Fix start screen (Space doesn't start game yet) ✅
 *  - Make movement continuous ✅
 *  - Prevent going off-screen ✅
 *  - Make it so you cant go opposite of where you are facing currently ✅
 *  - Add snake body ✅
 *  - Add food ✅
 *  - Detect collisions
 *  - Score label ✅
 *  - Game over screen
 */