package com.snake.snake;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.LinkedList;

public abstract class Player {
    private final double playerSize = 20;
    public static final int TILE_SIZE = 20;
    public static final int GRID_SIZE = 500 / TILE_SIZE;
    protected final LinkedList<Integer> snakeBodyX = new  LinkedList<>();
    protected final LinkedList<Integer> snakeBodyY = new  LinkedList<>();
    public int snakeHeadX = 12;
    public int snakeHeadY = 12;
    private final IntegerProperty currentFacing = new SimpleIntegerProperty(0);
    private final IntegerProperty nextFacing = new SimpleIntegerProperty(0);
    protected ArrayList<Rectangle> body = new ArrayList<>();
    //0 = nothing, 1 = SOUTH, 2 = EAST, 3 = NORTH, 4 = WEST

    //Setters
    public void setCurrentFacing() {
        if (getNextFacing() != 0) {
            currentFacing.set(getNextFacing());
        }
    }
    public void setNextFacing(Integer newFacing) {
        int x;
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

    public void addNewBody(Pane root) {
        if (!snakeBodyX.isEmpty()) {
            body.add(new Rectangle(
                    snakeBodyX.getLast() * TILE_SIZE,
                    snakeBodyY.getLast() * TILE_SIZE,
                    playerSize,
                    playerSize
            ));
        } else {
            body.add(new Rectangle(
                    snakeHeadX * TILE_SIZE,
                    snakeHeadY * TILE_SIZE,
                    playerSize,
                    playerSize
            ));
        }
        snakeBodyX.add((int) body.getLast().getX()/TILE_SIZE);
        snakeBodyY.add((int) body.getLast().getY()/TILE_SIZE);
        Rectangle segment = body.getLast();
        segment.getStyleClass().add("body");
        root.getChildren().add(segment);
    }
    public void moveBodies() {
        if (!snakeBodyX.isEmpty()) {
            snakeBodyX.removeFirst();
            snakeBodyY.removeFirst();
            snakeBodyX.add(snakeHeadX);
            snakeBodyY.add(snakeHeadY);
            for (int i = 0; i < body.size(); i++) {
                Rectangle segment = body.get(i);
                segment.setX(snakeBodyX.get(i) * TILE_SIZE);
                segment.setY(snakeBodyY.get(i) * TILE_SIZE);
            }
        }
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
