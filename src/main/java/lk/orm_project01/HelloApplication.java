package lk.orm_project01;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private static Scene scene;
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("login (2).fxml")
        );

        Parent root = fxmlLoader.load();
        scene = new Scene(root, 1100, 667);
//        stage.getIcons().add(new Image(getClass().getResourceAsStream("/images/pallet.png")));


        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
    public static Parent loadFXML(String name) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(name + ".fxml"));
        return fxmlLoader.load();
    }
    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));

    }
}
