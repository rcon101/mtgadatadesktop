package com.dashjump;

import javafx.application.Application;
import javafx.stage.Stage;

/**
 * JavaFX application entry point.
 * Keep this class thin — all setup lives in GameDashJump.
 */
public class AppDashJump extends Application {

    @Override
    public void start(Stage primaryStage) {
        new GameDashJump(primaryStage).start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
