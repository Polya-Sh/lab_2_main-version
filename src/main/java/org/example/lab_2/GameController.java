package org.example.lab_2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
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


        if (event.getClickCount()>=2) {

            if (distance <= ball.getRadius()) {
                model.setScore(model.getScore() + 1);
            }
        if(model.isFlag_color()==true){
            model.setFlag_color(false);
            ball.setFill(Color.RED);
        ball.setStroke(Color.AQUA);
        }
        else{
            model.setFlag_color(true);
            ball.setFill(Color.AQUA);
            ball.setStroke(Color.RED);

        }

//        if (model.getScore()%2==0 && model.getScore()>0){
//        ball.setFill(Color.RED);
//        ball.setStroke(Color.AQUA);
//            }
//        }
//        else if(model.getScore()%2!=0 && model.getScore()>0){
//            ball.setFill(Color.AQUA);
//            ball.setStroke(Color.RED);

        }
        moveBallToRandomPosition();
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

    public void InBall(MouseEvent mouseEvent) {
        while(ball.getRadius()>=30) {
            ball.setRadius(ball.getRadius()-7);
        }
    }

    public void OutBall(MouseEvent mouseEvent) {
        while(ball.getRadius()<=50) {
            ball.setRadius(ball.getRadius()+3);
        }
    }
}