package com.mtgadatadesktop;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

/**
 * Main game screen shown after a successful login.
 * Equivalent to a MainActivity / GameActivity in Android.
 *
 * Extends StackPane so it can be passed directly to Navigator.navigateTo().
 * Replace buildContent() with your actual game canvas or scene graph.
 */
public class ScreenGame extends StackPane {

    @SuppressWarnings("unused")
    private final Navigator navigator;

    public ScreenGame(Navigator navigator) {
        this.navigator = navigator;
        buildUI();
    }

    private void buildUI() {
        setStyle("-fx-background-color: #0f3460;");
        getChildren().add(buildContent());
    }

    /**
     * Build the game content area.
     * Swap out the placeholder label for your actual game Node.
     */
    private BorderPane buildContent() {
        BorderPane root = new BorderPane();

        // TODO: replace with actual game content (Canvas, GameLoop, etc.)
        Label placeholder = new Label("Game goes here");
        placeholder.setStyle("-fx-font-size: 24px; -fx-text-fill: white;");
        BorderPane.setAlignment(placeholder, Pos.CENTER);
        root.setCenter(placeholder);

        return root;
    }
}
