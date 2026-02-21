package com.mtgadatadesktop;

import javafx.application.Application;
import javafx.stage.Stage;

/**
 * JavaFX application entry point.
 * Keep this class thin — all setup lives in GameMtgaDataDesktop.
 */
public class AppMtgaDataDesktop extends Application {

    @Override
    public void start(Stage primaryStage) {
        new GameMtgaDataDesktop(primaryStage).start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
