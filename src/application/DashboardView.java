package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class DashboardView {
    private final LibrarySystemMain mainApp;
    private TableView<RecentActivity> activityTable;

    public DashboardView(LibrarySystemMain app) {
        this.mainApp = app;
    }

    public Node getViewContent() {
        VBox content = new VBox(25);
        content.setPadding(new Insets(30));
        content.setStyle("-fx-background-color: #F8FAFC;");

        // 1. Title Section
        Text title = new Text("Library Overview");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        
        // 2. Stats Row (Restored from previous look)
        HBox cards = new HBox(20);
        cards.getChildren().addAll(
            createStatCard("Total Books", "12,450", "#DBEAFE", "#1E63D1"),
            createStatCard("Active Users", "3,200", "#F3E8FF", "#7C3AED"),
            createStatCard("Books Issued", "850", "#FEF3C7", "#D97706")
        );

        // 3. Recent Activity Section (Restoring the Table)
        VBox activitySection = new VBox(15);
        Label activityHeader = new Label("Recent Activity");
        activityHeader.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        
        activityTable = new TableView<>();
        setupActivityTable();
        loadDummyActivity(); // You can replace this with a database call later
        
        VBox.setVgrow(activityTable, Priority.ALWAYS);
        activitySection.getChildren().addAll(activityHeader, activityTable);

        content.getChildren().addAll(title, cards, activitySection);
        
        // Wrap in ScrollPane for MainLayout compatibility
        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: #F8FAFC;");
        
        return scrollPane;
    }

    private void setupActivityTable() {
        TableColumn<RecentActivity, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        
        TableColumn<RecentActivity, String> userCol = new TableColumn<>("User");
        userCol.setCellValueFactory(new PropertyValueFactory<>("user"));
        
        TableColumn<RecentActivity, String> actionCol = new TableColumn<>("Action");
        actionCol.setCellValueFactory(new PropertyValueFactory<>("action"));
        
        TableColumn<RecentActivity, String> targetCol = new TableColumn<>("Book/Target");
        targetCol.setCellValueFactory(new PropertyValueFactory<>("target"));

        activityTable.getColumns().addAll(dateCol, userCol, actionCol, targetCol);
        activityTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        activityTable.setPrefHeight(300);
    }

    private void loadDummyActivity() {
        ObservableList<RecentActivity> data = FXCollections.observableArrayList(
            new RecentActivity("2023-10-24 10:15", "Anonymous User", "Borrowed", "The Great Gatsby"),
            new RecentActivity("2023-10-24 11:30", "Anonymous User", "Returned", "Clean Code"),
            new RecentActivity("2023-10-24 12:00", "Anonymous User", "Added Book", "JavaFX Mastery")
        );
        activityTable.setItems(data);
    }

    private VBox createStatCard(String title, String val, String bgColor, String textColor) {
        VBox card = new VBox(10);
        card.setStyle("-fx-background-color: white; " +
                     "-fx-padding: 20; " +
                     "-fx-background-radius: 12; " +
                     "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.05), 10, 0, 0, 5);");
        card.setPrefWidth(250);

        Label t = new Label(title);
        t.setTextFill(Color.GRAY);
        
        Label v = new Label(val);
        v.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        v.setTextFill(Color.web(textColor));

        card.getChildren().addAll(t, v);
        return card;
    }

    // Data class for the Dashboard Table
    public static class RecentActivity {
        private String date, user, action, target;
        public RecentActivity(String d, String u, String a, String t) {
            this.date = d; this.user = u; this.action = a; this.target = t;
        }
        public String getDate() { return date; }
        public String getUser() { return user; }
        public String getAction() { return action; }
        public String getTarget() { return target; }
    }
}