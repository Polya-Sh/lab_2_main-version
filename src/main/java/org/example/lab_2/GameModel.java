package org.example.lab_2;

import javafx.beans.property.*;

public class GameModel {
    private IntegerProperty score = new SimpleIntegerProperty(0);
    private DoubleProperty ballX = new SimpleDoubleProperty();
    private DoubleProperty ballY = new SimpleDoubleProperty();

    private double dx = 2;
    private double dy = 2;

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

    public double getDx() {
        return dx;
    }

    public void setDx(double dx) {
        this.dx = dx;
    }

    public double getDy() {
        return dy;
    }

    public void setDy(double dy) {
        this.dy = dy;
    }
}