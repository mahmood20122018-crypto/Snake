package com.snake.snake;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class SnakeApplication extends Application {
    public static int screenSize= 500;
    @Override
    public void start(Stage stage) {
        Pane root = new Pane();
        StackPane preGame = new StackPane();
        Pane gameRoot = new Pane(root);
        Scene scene = new Scene(preGame, screenSize, screenSize);
        stage.resizableProperty().setValue(false);
        stage.setScene(scene);
        stage.setTitle("Snake");
        TheGame game = new TheGame();
        game.init(stage,root,preGame,gameRoot,scene);
        stage.show();
    }
}
/*
 * TODO:
 *  - Fix start screen (Space doesn't start game yet) ✅
 *  - Make movement continuous ✅
 *  - Prevent going off-screen (WIP)
 *  - Make it so you cant go opposite of where you are facing currently
 *  - Add snake body
 *  - Add food
 *  - Detect collisions
 *  - Score label
 *  - Game over screen
 */