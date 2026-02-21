package com.mtgadatadesktop;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * Login screen shown after the splash.
 * Equivalent to a LoginActivity in Android.
 *
 * Extends StackPane so it can be passed directly to Navigator.navigateTo().
 * Extend handleLogin() to add real authentication logic.
 */
public class ScreenLogin extends StackPane {

    private final Navigator navigator;

    public ScreenLogin(Navigator navigator) {
        this.navigator = navigator;
        buildUI();
    }

    private void buildUI() {
        setStyle("-fx-background-color: #1a1a2e;");

        // --- Header ---
        Label titleLabel = new Label("MtgaDataDesktop");
        titleLabel.setStyle(
            "-fx-font-size: 32px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: white;"
        );

        Label subtitleLabel = new Label("Sign in to continue");
        subtitleLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #aaaaaa;");

        // --- Fields ---
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(Double.MAX_VALUE);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(Double.MAX_VALUE);

        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: #ff6b6b; -fx-font-size: 12px;");
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);

        // --- Button ---
        Button loginButton = new Button("Log In");
        loginButton.setMaxWidth(Double.MAX_VALUE);
        loginButton.setDefaultButton(true);
        loginButton.setOnAction(e -> handleLogin(
            usernameField.getText(),
            passwordField.getText(),
            errorLabel
        ));

        // --- Card layout ---
        VBox card = new VBox(12,
            titleLabel,
            subtitleLabel,
            usernameField,
            passwordField,
            errorLabel,
            loginButton
        );
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(36));
        card.setMaxWidth(320);
        card.setStyle(
            "-fx-background-color: #16213e;" +
            "-fx-background-radius: 8;"
        );

        StackPane.setAlignment(card, Pos.CENTER);
        getChildren().add(card);
    }

    /**
     * Replace this with real authentication (e.g. API call, local DB check).
     * Run any blocking work off the FX thread and navigate only on success.
     */
    private void handleLogin(String username, String password, Label errorLabel) {
        if (username.isBlank() || password.isBlank()) {
            errorLabel.setText("Please enter your username and password.");
            errorLabel.setVisible(true);
            errorLabel.setManaged(true);
            return;
        }

        // TODO: replace with real auth
        navigator.navigateTo(new ScreenGame(navigator));
    }
}
