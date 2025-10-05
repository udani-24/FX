package edu.icet.ecom;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppInitializer extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/edu/icet/ecom/view/login.fxml"));
        Scene scene = new Scene(loader.load());
        scene.getStylesheets().add(getClass().getResource("/edu/icet/ecom/css/style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Clothify POS - Login");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
