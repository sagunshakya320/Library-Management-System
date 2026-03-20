package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class MainLayout extends BorderPane {
    private final LibrarySystemMain mainApp;
    private final StackPane contentArea = new StackPane();

    public MainLayout(LibrarySystemMain app) {
        this.mainApp = app;
        this.setLeft(createSidebar());
        this.setCenter(contentArea);
    }

    public void setPage(Node node) {
        contentArea.getChildren().setAll(node);
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(10);
        sidebar.setPrefWidth(240);
        sidebar.setStyle("-fx-background-color: #0F172A; -fx-padding: 30 20;");

        Text logo = new Text("LibraSys");
        logo.setFill(Color.WHITE);
        logo.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        VBox.setMargin(logo, new Insets(0, 0, 20, 0));

        // Navigation Links
        sidebar.getChildren().addAll(
            logo,
            createNavLink("Dashboard", e -> mainApp.showDashboard()),
            createNavLink("Manage Books", e -> {}), // Add actions as needed
            createNavLink("Manage Users", e -> {}),
            createNavLink("Transactions", e -> mainApp.showTransactions()),
            createNavLink("Settings", e -> {})
        );

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        sidebar.getChildren().add(spacer);

        Button logoutBtn = new Button("← Logout");
        logoutBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #94A3B8; -fx-cursor: hand;");
        logoutBtn.setOnAction(e -> mainApp.showLoginForm());
        sidebar.getChildren().add(logoutBtn);

        return sidebar;
    }

    private Button createNavLink(String text, javafx.event.EventHandler<javafx.event.ActionEvent> event) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #94A3B8; -fx-padding: 12 15; -fx-background-radius: 8; -fx-cursor: hand;");
        
        // Simple hover effect
        btn.setOnMouseEntered(e -> btn.setStyle(btn.getStyle() + "-fx-background-color: #1E293B;"));
        btn.setOnMouseExited(e -> btn.setStyle(btn.getStyle().replace("-fx-background-color: #1E293B;", "")));
        
        btn.setOnAction(event);
        return btn;
    }
}