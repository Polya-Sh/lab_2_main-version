package org.example.lab_2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import java.util.Random;

public class GameController {
    private GameModel model = new GameModel();
    private Random random = new Random();

    @FXML private Label scoreLabel;
    @FXML private Pane GamePanel;
    @FXML private BorderPane BorderPanel;
    @FXML private Circle ball;

    public void initialize() {
        scoreLabel.textProperty().bind(
                javafx.beans.binding.Bindings.concat("Счет: ", model.scoreProperty())
        );

        GamePanel.widthProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.doubleValue() > 0 && GamePanel.getHeight() > 0) {
                model.setBallX(GamePanel.getWidth() / 2);
                model.setBallY(GamePanel.getHeight() / 2);
            }
        });

        GamePanel.heightProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.doubleValue() > 0 && GamePanel.getWidth() > 0) {
                model.setBallX(GamePanel.getWidth() / 2);
                model.setBallY(GamePanel.getHeight() / 2);
            }
        });

        ball.centerXProperty().bind(model.ballXProperty());
        ball.centerYProperty().bind(model.ballYProperty());
    }

    @FXML
    public void handleMouseClick(MouseEvent event) {
        double dx = event.getX() - ball.getCenterX();
        double dy = event.getY() - ball.getCenterY();
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance <= ball.getRadius()) {
            model.setScore(model.getScore() + 1);
            moveBallToRandomPosition();
        }
    }

    private void moveBallToRandomPosition() {
        double newX = ball.getRadius() +
                random.nextDouble() * (GamePanel.getWidth() - 2 * ball.getRadius());
        double newY = ball.getRadius() +
                random.nextDouble() * (GamePanel.getHeight() - 2 * ball.getRadius());

        model.setBallX(newX);
        model.setBallY(newY);
    }

    @FXML
    public void GameButtonClick(MouseEvent mouseEvent) {
    }
}