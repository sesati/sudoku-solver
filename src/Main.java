import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        BorderPane vbox = FXMLLoader.load(getClass().getResource("/fxml/gui.fxml"));

        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("Sudoku Solver");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}