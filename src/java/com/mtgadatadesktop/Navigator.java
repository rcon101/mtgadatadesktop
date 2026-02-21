package com.mtgadatadesktop;

import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

/**
 * Manages screen transitions within a single JavaFX Scene.
 *
 * Rather than calling stage.setScene() for each screen (which causes a full
 * window repaint and loses focus/state), Navigator swaps the content of the
 * one persistent root StackPane. Think of it like a FragmentManager in Android.
 *
 * To navigate:
 *   navigator.navigateTo(new ScreenLogin(navigator));
 *
 * To add a transition animation, override or extend navigateTo().
 */
public class Navigator {

    private final StackPane root;

    public Navigator(StackPane root) {
        this.root = root;
    }

    /**
     * Replace the current screen with {@code screen}.
     * Must be called on the JavaFX Application Thread.
     */
    public void navigateTo(Parent screen) {
        root.getChildren().setAll(screen);
    }
}
