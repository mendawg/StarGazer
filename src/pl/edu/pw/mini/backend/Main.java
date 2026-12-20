package pl.edu.pw.mini.backend;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

public class Main extends Application {
        @Override
        public void start(Stage stage) {
            Label tekst = new Label("tekst");

            VBox uklad = new VBox(15, tekst);
            uklad.setAlignment(Pos.CENTER);

            Scene scena = new Scene(uklad, 400, 250);

            stage.setTitle("aplikacja");
            stage.setScene(scena);
            stage.show();
        }

        public static void main(String[] args) {
            launch(args);
        }
}
