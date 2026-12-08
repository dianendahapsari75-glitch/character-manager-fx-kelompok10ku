
package com.unpri.charactermanager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
            getClass().getResource(
                "/com/unpri/charactermanager/view/CharacterView.fxml"
            )
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Character Manager FX");
        stage.setScene(scene);
        stage.setWidth(900);
        stage.setHeight(650);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
