package com.snake.snake;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public abstract class Player {
    private final double playerSize = 20;
    public static final int TILE_SIZE = 20;
    public static final int GRID_SIZE = 500 / TILE_SIZE;
    public int snakeX = 12;
    public int snakeY = 12;
    private final IntegerProperty currentFacing = new SimpleIntegerProperty(0);
    //0 = nothing, 1 = SOUTH, 2 = EAST, 3 = NORTH, 4 = WEST
    private final IntegerProperty nextFacing = new SimpleIntegerProperty(0);
    //0 = nothing, 1 = SOUTH, 2 = EAST, 3 = NORTH, 4 = WEST

    //Setters
    public void setCurrentFacing() {
        if (getNextFacing() != 0) {
            currentFacing.set(getNextFacing());
        }
    }
    public void setNextFacing(Integer newFacing) {
        int x = 0;
        if (newFacing < 3) { //0,1,2
            x = newFacing+2;
        } else { //3,4
            x = newFacing-2;
        }
        if (getNextFacing() == 0) {
            if ((newFacing < 5 &&  newFacing > 0) &&
                    currentFacing.get() != x
            ) {
                nextFacing.set(newFacing);
            }
        }
    }
    public void resetNextFacing() {
        nextFacing.set(0);
    }

    //Getters
    public int getCurrentFacing() {
        return currentFacing.get();
    }
    public IntegerProperty currentFacingProperty() {
        return currentFacing;
    }
    public int getNextFacing() {
        return nextFacing.get();
    }
    public IntegerProperty nextFacingProperty() {
        return nextFacing;
    }
    public double getPlayerSize() {
        return playerSize;
    }
}
