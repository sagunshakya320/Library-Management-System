package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class LoginForm {

    private final LibrarySystemMain mainApp;
    private TextField userField;
    private PasswordField passField;

    public LoginForm(LibrarySystemMain app) {
        this.mainApp = app;
    }

    public Scene getScene() {
        VBox root = new VBox();
        root.setAlignment(Pos.CENTER);
        root.setPadding(AppConstants.PADDING_30);
        root.setStyle("-fx-background-color: #F8FAFC;"); // Light blue-grey background

        // --- Main Form Panel ---
        VBox formPanel = new VBox(20);
        formPanel.setAlignment(Pos.CENTER);
        formPanel.setMaxWidth(400);
        formPanel.setStyle(AppConstants.BADGE_ISSUED);
        formPanel.setPadding(new Insets(40));

        // Logo/Icon Header (Blue circle with icon)
        StackPane logoContainer = new StackPane();
        logoContainer.setPrefSize(60, 60);
        logoContainer.setMaxSize(60, 60);
        logoContainer.setStyle("-fx-background-color: #EBF4FF; -fx-background-radius: 30; -fx-border-color: #BFDBFE; -fx-border-radius: 30;");
        
        Text logoIcon = new Text("📖"); // Using an emoji or a simple character
        logoIcon.setFont(Font.font(24));
        logoContainer.getChildren().add(logoIcon);

        // Titles
        Text titleText = new Text("Library Management System");
        titleText.setFont(AppConstants.TITLE_LARGE);
        
        Text subTitleText = new Text("Please enter your details to sign in");
        subTitleText.setFont(AppConstants.LABEL_FONT_9);
        subTitleText.setFill(Color.GRAY);

        // Input Fields
        userField = new TextField();
        userField.setPromptText("Username");
        userField.setStyle(AppConstants.FIELD_STYLE);
        userField.setPrefHeight(40);

        passField = new PasswordField();
        passField.setPromptText("Password");
        passField.setStyle(AppConstants.FIELD_STYLE);
        passField.setPrefHeight(40);

        // Options Row (Remember me & Forgot Password)
        HBox options = new HBox();
        options.setAlignment(Pos.CENTER_LEFT);
        CheckBox rememberMe = new CheckBox("Remember me");
        rememberMe.setStyle("-fx-font-size: 11px;");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Hyperlink forgotPass = new Hyperlink("Forgot password?");
        forgotPass.setStyle("-fx-font-size: 11px; -fx-text-fill: #1E63D1;");
        options.getChildren().addAll(rememberMe, spacer, forgotPass);

        // Login Button
        Button loginBtn = new Button("Login →");
        loginBtn.setStyle(AppConstants.BLUE_BUTTON_STYLE);
        loginBtn.setMinWidth(320);
        loginBtn.setPrefHeight(45);
        loginBtn.setCursor(javafx.scene.Cursor.HAND);
        
        // --- BUTTON ACTION: DATABASE CHECK ---
        loginBtn.setOnAction(e -> handleLogin());

        // Footer / Registration Link
        VBox footerBox = new VBox(5);
        footerBox.setAlignment(Pos.CENTER);
        Label assistLabel = new Label("Need assistance?");
        assistLabel.setTextFill(Color.GRAY);
        Hyperlink registerLink = new Hyperlink("Register New User");
        registerLink.setStyle("-fx-font-weight: bold; -fx-text-fill: #1E63D1;");
        
        // Navigation to Registration
        registerLink.setOnAction(e -> mainApp.showRegistrationForm());
        
        footerBox.getChildren().addAll(assistLabel, registerLink);

        // Assemble Form
        formPanel.getChildren().addAll(
            logoContainer, titleText, subTitleText, 
            userField, passField, options, 
            loginBtn, footerBox
        );

        // Institutional Copyright
        Label copyright = new Label("© 2024 INSTITUTIONAL LIBRARY SYSTEM. ALL RIGHTS RESERVED.");
        copyright.setFont(Font.font("Arial", 9));
        copyright.setTextFill(Color.LIGHTGRAY);
        VBox.setMargin(copyright, new Insets(20, 0, 0, 0));

        root.getChildren().addAll(formPanel, copyright);
        
        return new Scene(root, 1024, 768);
    }

    private void handleLogin() {
        String username = userField.getText().trim();
        String password = passField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Login Error", "Please enter both username and password.");
            return;
        }

        // Database Query
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                // SUCCESS: Switch to Dashboard
                showAlert(Alert.AlertType.INFORMATION,"Success!", "Login SuccessFull");
                mainApp.showDashboard(); 
            } else {
                // FAILURE: Show error
                showAlert(Alert.AlertType.ERROR, "Authentication Failed", "Invalid username or password.");
            }

        } catch (SQLException ex) {
            showAlert(Alert.AlertType.ERROR, "System Error", "Database connection failed: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}