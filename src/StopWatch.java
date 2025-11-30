import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;


public class StopWatch {
    private int seconds;
    private Timeline timeline;

    public void show() {
        Stage stage = new Stage();
        stage.setTitle("Stopwatch");

        Label timeLabel = new Label("00:00:00");
        timeLabel.setStyle("-fx-font-size: 32px; -fx-padding: 10;");

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    seconds++;
                    timeLabel.setText(formatTime(seconds));
                })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);

        Button startButton = new Button("Start");
        startButton.setOnAction(e -> {
            timeline.play();
            timeLabel.setStyle("-fx-font-size: 32px; -fx-padding: 10; -fx-text-fill: green;");
        });

        Button stopButton = new Button("Stop");
        stopButton.setOnAction(e -> {
            timeline.stop();
            timeLabel.setStyle("-fx-font-size: 32px; -fx-padding: 10; -fx-text-fill: red;");
        });

        Button resetButton = new Button("Reset");
        resetButton.setOnAction(e -> {
            timeline.stop();
            seconds = 0;
            timeLabel.setText("00:00:00");
            timeLabel.setStyle("-fx-font-size: 32px; -fx-padding: 10; -fx-text-fill: black;");
        });

        HBox swButtons = new HBox(10, startButton, resetButton, stopButton);

        VBox layout = new VBox(15, timeLabel, swButtons);
        layout.setStyle("-fx-padding: 20;");

        stage.setScene(new Scene(layout, 250, 150));
        stage.show();
    }
    private String formatTime (int totalSeconds) {
        int h = totalSeconds / 3600;
        int m = (totalSeconds % 3600) / 60;
        int s = totalSeconds % 60;
        return String.format("%02d:%02d:%02d", h, m, s);
    }
}
