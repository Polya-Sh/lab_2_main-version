package org.example.lab_2;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class GameController {
    private GameModel gameModel = new GameModel();
    private Random random = new Random();
    public Label PauseLabel;
    private boolean isMoving = true;
    private Timer gameTimer;

    @FXML private Label scoreLabel;
    @FXML private Pane gamePanel;
    @FXML private Circle ball;

    private void startAnimation() {
        gameTimer = new Timer();
        gameTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                if (isMoving) {
                    Platform.runLater(() -> moveBallSmoothly());
                }
            }
        }, 0, 16);
    }

    @FXML
    public void initialize() {
        scoreLabel.textProperty().bind(
                javafx.beans.binding.Bindings.concat("Счет: ", gameModel.scoreProperty())
        );

        gamePanel.widthProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.doubleValue() > 0 && gamePanel.getHeight() > 0) {
                gameModel.setBallX(gamePanel.getWidth() / 2);
                gameModel.setBallY(gamePanel.getHeight() / 2);
                gameModel.setTargetX(gameModel.getBallX());
                gameModel.setTargetY(gameModel.getBallY());
            }
        });

        gamePanel.heightProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.doubleValue() > 0 && gamePanel.getWidth() > 0) {
                gameModel.setBallX(gamePanel.getWidth() / 2);
                gameModel.setBallY(gamePanel.getHeight() / 2);
                gameModel.setTargetX(gameModel.getBallX());
                gameModel.setTargetY(gameModel.getBallY());
            }
        });

        ball.centerXProperty().bind(gameModel.ballXProperty());
        ball.centerYProperty().bind(gameModel.ballYProperty());
        startAnimation();
    }

    @FXML
    public void onBallClick(MouseEvent event) {
        if (event.getClickCount() >= 2) {
            double dx = event.getX() - ball.getCenterX();
            double dy = event.getY() - ball.getCenterY();
            double distance = Math.sqrt(dx * dx + dy * dy);

            if (distance <= ball.getRadius()) {
                gameModel.setScore(gameModel.getScore() + 1);
            }

            gameModel.setRandomR();
            gameModel.setRandomG();
            gameModel.setRandomB();
            ball.setFill(Color.rgb(gameModel.getR(), gameModel.getG(), gameModel.getB()));
        }

        event.consume();
    }

    private void moveBallSmoothly() {
        if (random.nextDouble() < 0.02) {
            double newTargetX = ball.getRadius() +
                    random.nextDouble() * (gamePanel.getWidth() - 2 * ball.getRadius());
            double newTargetY = ball.getRadius() +
                    random.nextDouble() * (gamePanel.getHeight() - 2 * ball.getRadius());

            gameModel.setTargetX(newTargetX);
            gameModel.setTargetY(newTargetY);
        }

        double currentX = gameModel.getBallX();
        double currentY = gameModel.getBallY();
        double targetX = gameModel.getTargetX();
        double targetY = gameModel.getTargetY();

        double dx = targetX - currentX;
        double dy = targetY - currentY;
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance > 1) {
            double step = Math.min(gameModel.getSpeed(), distance);
            double angle = Math.atan2(dy, dx);

            double newX = currentX + Math.cos(angle) * step;
            double newY = currentY + Math.sin(angle) * step;

            gameModel.setBallX(newX);
            gameModel.setBallY(newY);
        }
    }

    @FXML
    public void onMouseEnterBall(MouseEvent event) {
        double newRadius = Math.max(30, ball.getRadius() - 7);
        ball.setRadius(newRadius);
    }

    @FXML
    public void onMouseExitBall(MouseEvent event) {
        double newRadius = Math.min(50, ball.getRadius() + 3);
        ball.setRadius(newRadius);
    }

    @FXML
    public void onPaneClick(MouseEvent event) {
        double dx = event.getX() - ball.getCenterX();
        double dy = event.getY() - ball.getCenterY();
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance > ball.getRadius()) {
            isMoving = !isMoving;
            PauseLabel.setText(isMoving ? "" : "Пауза");
        }
    }
}