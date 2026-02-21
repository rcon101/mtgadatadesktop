package com.mtgadatadesktop;

import javafx.animation.PauseTransition;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

/**
 * Splash screen shown on launch.
 * Equivalent to a SplashActivity in Android.
 *
 * Extends StackPane so it can be passed directly to Navigator.navigateTo().
 * The transition timer starts as soon as this screen is constructed.
 *
 * Add background initialisation tasks (asset loading, config fetching, etc.)
 * here before calling navigator.navigateTo() in the onFinished handler.
 */
public class ScreenSplash extends StackPane {

    private static final double DISPLAY_SECONDS = 2.0;

    public ScreenSplash(Navigator navigator) {
        buildUI();

        PauseTransition pause = new PauseTransition(Duration.seconds(DISPLAY_SECONDS));
        pause.setOnFinished(e -> navigator.navigateTo(new ScreenLogin(navigator)));
        pause.play();
    }

    private void buildUI() {
        setStyle("-fx-background-color: #1a1a2e;");

        Label titleLabel = new Label("MtgaDataDesktop");
        titleLabel.setStyle(
            "-fx-font-size: 52px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: white;"
        );

        Label loadingLabel = new Label("Loading...");
        loadingLabel.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #aaaaaa;"
        );

        VBox content = new VBox(16, titleLabel, loadingLabel);
        content.setAlignment(Pos.CENTER);
        getChildren().add(content);
    }
}
