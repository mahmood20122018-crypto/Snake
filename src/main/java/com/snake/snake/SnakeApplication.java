package com.snake.snake;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class SnakeApplication extends Application {
    public static int screenSize= 500;
    @Override
    public void start(Stage stage) {
        Pane root = new Pane();
        Pane preStart = new Pane(root);
        Pane gameRoot = new Pane(root);
        Scene scene = new Scene(preStart, screenSize, screenSize);
        stage.resizableProperty().setValue(false);
        stage.setScene(scene);
        stage.setTitle("Snake");
        TheGame game = new TheGame();
        game.init(stage,root,preStart,gameRoot,scene);
        stage.show();
        System.out.println("Made it to the stage");
    }
}
/*
 * TODO:
 *  - Fix start screen (Space doesn't start game yet) ✅
 *  - Make movement continuous
 *  - Prevent going off-screen
 *  - Add snake body
 *  - Add food
 *  - Detect collisions
 *  - Score label
 *  - Game over screen
 */