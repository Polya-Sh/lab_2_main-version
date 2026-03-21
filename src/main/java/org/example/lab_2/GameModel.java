package org.example.lab_2;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

import java.util.Random;

public class GameModel {
    private final Random random = new Random();

    private int red;
    private int green;
    private int blue;
    private double speed = 3.0;

    private final IntegerProperty score = new SimpleIntegerProperty(0);
    private final DoubleProperty ballX = new SimpleDoubleProperty();
    private final DoubleProperty ballY = new SimpleDoubleProperty();
    private final DoubleProperty targetX = new SimpleDoubleProperty();
    private final DoubleProperty targetY = new SimpleDoubleProperty();

    public int getScore() {
        return score.get();
    }

    public IntegerProperty scoreProperty() {
        return score;
    }

    public void setScore(int score) {
        this.score.set(score);
    }

    public double getBallX() {
        return ballX.get();
    }

    public DoubleProperty ballXProperty() {
        return ballX;
    }

    public void setBallX(double ballX) {
        this.ballX.set(ballX);
    }

    public double getBallY() {
        return ballY.get();
    }

    public DoubleProperty ballYProperty() {
        return ballY;
    }

    public void setBallY(double ballY) {
        this.ballY.set(ballY);
    }

    public double getTargetX() {
        return targetX.get();
    }


    public void setTargetX(double targetX) {
        this.targetX.set(targetX);
    }

    public double getTargetY() {
        return targetY.get();
    }


    public void setTargetY(double targetY) {
        this.targetY.set(targetY);
    }

    public double getSpeed() {
        return speed;
    }

    public int getR() {
        return red;
    }

    public void setRandomR() {
        this.red = random.nextInt(1, 255);
    }

    public int getG() {
        return green;
    }

    public void setRandomG() {
        this.green = random.nextInt(1, 255);
    }

    public int getB() {
        return blue;
    }

    public void setRandomB() {
        this.blue = random.nextInt(1, 255);
    }
}