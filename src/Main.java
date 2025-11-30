import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        MemberView memberView = new MemberView();
        Button openStopwatch = new Button("Open Stopwatch");
        openStopwatch.setOnAction(e -> new StopWatch().show());

        VBox root = new VBox(10);

        root.getChildren().addAll(memberView.getView(), openStopwatch);

        stage.setScene(new Scene(root, 1000, 500));
        stage.setTitle("Add Member");
        stage.show();
    }
}