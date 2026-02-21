package com.mtgadatadesktop;

import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * Owns the primary Stage, the single persistent Scene, and the Navigator.
 *
 * Only one Scene is ever created for the lifetime of the app. All screen
 * changes go through Navigator, which swaps content inside the root StackPane
 * rather than replacing the Scene — keeping the window stable and flicker-free.
 *
 * Add global CSS, key bindings, or scene-level listeners here.
 */
public class WindowMain {

    public static final int    WIDTH  = 800;
    public static final int    HEIGHT = 500;
    public static final String TITLE  = "MtgaDataDesktop";

    private final Stage     stage;
    private final Navigator navigator;

    public WindowMain(Stage stage) {
        this.stage = stage;

        StackPane root = new StackPane();
        Scene scene = new Scene(root, WIDTH, HEIGHT);

        stage.setTitle(TITLE);
        stage.setScene(scene);
        stage.setMinWidth(WIDTH);
        stage.setMinHeight(HEIGHT);
        stage.setResizable(true);

        this.navigator = new Navigator(root);
    }

    /** Returns the Navigator so GameMtgaDataDesktop can drive screen transitions. */
    public Navigator getNavigator() {
        return navigator;
    }

    public void show() {
        stage.show();
    }
}
