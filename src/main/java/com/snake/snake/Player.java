package com.snake.snake;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public abstract class Player {
    private final double playerSize = 50;
    private final DoubleProperty offsetX = new SimpleDoubleProperty(0);
    private final DoubleProperty offsetY = new SimpleDoubleProperty(0);
    private final IntegerProperty facing = new SimpleIntegerProperty(0);
    //0 = North, 1 = West, 2 = South, 3 = East

    //Setters
    public void setOffsetX(double newOffsetX) {
        if(newOffsetX <= SnakeApplication.screenSize) {
            offsetX.set(newOffsetX);
        }
    }
    public void setOffsetY(double newOffsetY) {
        if (newOffsetY <= SnakeApplication.screenSize) {
            offsetY.set(newOffsetY);
        }
    }
    public void setFacing(Integer newFacing) {
        if (newFacing < 4 &&  newFacing >= 0) {
            facing.set(newFacing);
        }
    }

    //Getters
    public DoubleProperty offsetXProperty() {
        return offsetX;
    }
    public DoubleProperty offsetYProperty() {
        return offsetY;
    }
    public double getOffsetX() {
        return offsetX.get();
    }
    public double getOffsetY() {
        return offsetY.get();
    }
    public int getFacing() {
        return facing.get();
    }
    public IntegerProperty facingProperty() {
        return facing;
    }
    public double getPlayerSize() {
        return playerSize;
    }
}
