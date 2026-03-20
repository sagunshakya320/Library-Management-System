package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;

public class LibrarySystemMain extends Application {

    private Stage primaryStage;
    private MainLayout mainLayout;
    private Scene loginScene;
    private Scene registerScene;
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle(" Library Management System");

        // Set up the scene objects by passing *this* class context
        // to them, enabling them to call switch functions back.
        LoginForm loginForm = new LoginForm(this);
        RegistrationForm registerForm = new RegistrationForm(this);
        
        this.loginScene = loginForm.getScene();
        this.registerScene = registerForm.getScene();

        // Start with the Login Screen
        showLoginForm();
        primaryStage.show();
    }

    // Methods to switch views
    public void showDashboard() {
        ensureMainLayout();
        DashboardView dashboard = new DashboardView(this);
        mainLayout.setPage(dashboard.getViewContent()); // Changed from getScene
        primaryStage.setTitle("LMS - Dashboard");
    }

    public void showTransactions() {
        ensureMainLayout();
        TransactionsView trans = new TransactionsView(this);
        mainLayout.setPage(trans.getViewContent());
        primaryStage.setTitle("LMS - Transactions");
    }

    private void ensureMainLayout() {
        if (mainLayout == null) {
            mainLayout = new MainLayout(this);
            Scene scene = new Scene(mainLayout, 1280, 800);
            primaryStage.setScene(scene);
        }
    }
    
    public void showLoginForm() {
        mainLayout = null; // Reset layout on logout
        LoginForm loginForm = new LoginForm(this);
        primaryStage.setScene(loginForm.getScene());
    }
    public void showRegistrationForm() {
        primaryStage.setScene(registerScene);
    }

    public static void main(String[] args) {
        launch(args);
    }
}