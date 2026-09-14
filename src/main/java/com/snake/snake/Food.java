package com.snake.snake;

import javafx.scene.shape.Rectangle;

import java.util.Random;

public class Food extends Player {
    private final double foodSize = 20;
    public int foodX;
    public int foodY;
    public int counter = 0;
    public Rectangle apple = new Rectangle();

    public void spawnFood() {
        Random rand = new Random();
        foodX = rand.nextInt(GRID_SIZE);
        foodY = rand.nextInt(GRID_SIZE);

        apple.setX(foodX * TILE_SIZE);
        apple.setY(foodY * TILE_SIZE);
        apple.setHeight(foodSize);
        apple.setWidth(foodSize);

        apple.getStyleClass().add("apple");
    }
    public void foodCheck() {
        if (foodX == snakeX && foodY == snakeY) {
            spawnFood();
            counter++;
        }
    }

    //Getters
    public double getFoodSize() {
        return foodSize;
    }
}
