package com.dashjump;

import javafx.stage.Stage;

/**
 * Central application controller. Creates the window and kicks off navigation.
 * Equivalent to the class that wires Activities together in Android.
 *
 * Navigation flow:  ScreenSplash → ScreenLogin → ScreenGame
 * All transitions go through the Navigator — no Stage/Scene replacement needed.
 */
public class GameDashJump {

    private final WindowMain window;
    private final Navigator  navigator;

    public GameDashJump(Stage stage) {
        window    = new WindowMain(stage);
        navigator = window.getNavigator();
    }

    /** Entry point — called by AppDashJump.start(). */
    public void start() {
        window.show();
        navigator.navigateTo(new ScreenSplash(navigator));
    }
}
