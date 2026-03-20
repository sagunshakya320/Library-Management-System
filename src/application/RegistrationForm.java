package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class RegistrationForm {

    private final LibrarySystemMain mainApp;
    private TextField userField;
    private PasswordField passField;

    public RegistrationForm(LibrarySystemMain app) {
        this.mainApp = app;
    }

    public Scene getScene() {
        VBox root = new VBox();
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #F8FAFC;");

        VBox formPanel = new VBox(20);
        formPanel.setAlignment(Pos.CENTER);
        formPanel.setMaxWidth(380);
        formPanel.setStyle(AppConstants.BADGE_ISSUED);
        formPanel.setPadding(new Insets(40));

        Text titleText = new Text("Create Account");
        titleText.setFont(AppConstants.TITLE_BOLD_18);
        Text subTitleText = new Text("Join the Library Management System");
        subTitleText.setFill(Color.GRAY);

        userField = new TextField();
        passField = new PasswordField();

        formPanel.getChildren().addAll(
            titleText, subTitleText,
            createLabelledBox("Username", userField, "Enter your username"),
            createLabelledBox("Password", passField, "Enter your password")
        );

        Button registerBtn = new Button("Register");
        registerBtn.setStyle(AppConstants.BLUE_BUTTON_STYLE);
        registerBtn.setMinWidth(300);
        registerBtn.setPrefHeight(45);
        
        registerBtn.setOnAction(e -> handleRegistration());

        Hyperlink loginLink = new Hyperlink("← Already have an account? Login");
        loginLink.setOnAction(e -> mainApp.showLoginForm());

        formPanel.getChildren().addAll(registerBtn, loginLink);
        root.getChildren().add(formPanel);

        return new Scene(root, 1024, 768);
    }

    private void handleRegistration() {
        String user = userField.getText().trim(); // Trim removes accidental spaces
        String pass = passField.getText();

        if (user.isEmpty() || pass.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Registration Error", "Please enter both a username and password.");
            return;
        }

        
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, user);
            pstmt.setString(2, pass);
            pstmt.executeUpdate();
            
            showAlert(Alert.AlertType.INFORMATION, "Success", "Registration Complete! You can now login.");
            mainApp.showLoginForm(); 
            
        } catch (SQLException ex) {
            // This catches the UNIQUE constraint violation (Username taken)
            showAlert(Alert.AlertType.ERROR, "Database Error", "Registration failed. This username is already taken. Please try another one.");
            ex.printStackTrace();
        }
    }

    private VBox createLabelledBox(String labelName, Control input, String prompt) {
        Label label = new Label(labelName);
        label.setFont(AppConstants.LABEL_FONT_9);
        if (input instanceof TextField) ((TextField) input).setPromptText(prompt);
        input.setStyle(AppConstants.FIELD_STYLE);
        return new VBox(5, label, input);
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}











