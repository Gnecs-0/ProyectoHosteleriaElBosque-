package cl.duoc.hosteleria;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("hosteleria-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1900, 900);
        stage.setTitle("Hosteleria el Bosque");
        stage.setScene(scene);
        stage.show();
    }
}
