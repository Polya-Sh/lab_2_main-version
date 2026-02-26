package org.example.lab_2;

import javafx.beans.property.*;

import java.util.Random;

public class GameModel {
    private Random rand;
    private double r;

    public boolean isFlag_color() {
        return flag_color;
    }

    public void setFlag_color(boolean flag_color) {
        this.flag_color = flag_color;
    }

    private boolean flag_color = true;


    public double getR() {
        return r;
    }

    public void setR() {
        this.r = rand.nextDouble(1, 255);
    }

    public double getG() {
        return g;
    }

    public void setG() {
        this.g = rand.nextDouble(1, 255);
    }

    public double getB() {
        return b;
    }

    public void setB() {
        this.b = rand.nextDouble(1, 255);
    }

    private double g;
    private double b;

    private IntegerProperty score = new SimpleIntegerProperty(0);
    private DoubleProperty ballX = new SimpleDoubleProperty();
    private DoubleProperty ballY = new SimpleDoubleProperty();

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
}