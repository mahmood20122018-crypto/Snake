package com.snake.snake;

import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

import java.util.Random;

public class Food extends Player {
    public int foodX;
    public int foodY;
    public int counter = 0;
    public Rectangle apple = new Rectangle();

    public void spawnFood() {
        double foodSize = 20;
        Random rand = new Random();
        foodX = rand.nextInt(GRID_SIZE);
        foodY = rand.nextInt(GRID_SIZE);

        apple.setX(foodX * TILE_SIZE);
        apple.setY(foodY * TILE_SIZE);
        apple.setHeight(foodSize);
        apple.setWidth(foodSize);

        apple.getStyleClass().add("apple");
    }
    public void foodCheck(Pane root) {
        if (foodX == snakeHeadX && foodY == snakeHeadY) {
            spawnFood();
            counter++;
            addNewBody(root);
        }
    }
}
