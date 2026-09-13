package com.snake.snake;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public abstract class Player {
    private final double playerSize = 50;
    public static final int TILE_SIZE = 20;
    public static final int GRID_WIDTH = 500 / TILE_SIZE;   // 25
    public static final int GRID_HEIGHT = 500 / TILE_SIZE;  // 25
    public int snakeX = 12;
    public int snakeY = 12;
    private final IntegerProperty currentFacing = new SimpleIntegerProperty(0);
    //0 = North, 1 = West, 2 = South, 3 = East
    private final IntegerProperty nextFacing = new SimpleIntegerProperty(0);
    //0 = nothing, 1 = NORTH, 2 = WEST, 3 = SOUTH, 4 = EAST

    //Setters
    public void setCurrentFacing() {
        if (getNextFacing() != 0) {
            currentFacing.set(getNextFacing());
        }
    }
    public void setNextFacing(Integer newFacing) {
        if (getNextFacing() == 0) {
            if (newFacing < 5 &&  newFacing > 0) {
                currentFacing.set(newFacing);
            }
        }
    }
    public void resetNextFacing() {
        currentFacing.set(0);
    }

    //Getters
    public int getCurrentFacing() {
        return currentFacing.get();
    }
    public IntegerProperty currentFacingProperty() {
        return currentFacing;
    }
    public int getNextFacing() {
        return currentFacing.get();
    }
    public IntegerProperty nextFacingProperty() {
        return currentFacing;
    }
    public double getPlayerSize() {
        return playerSize;
    }
}
