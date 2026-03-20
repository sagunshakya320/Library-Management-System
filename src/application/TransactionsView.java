package application;

import java.sql.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.*;

public class TransactionsView {
    private final LibrarySystemMain mainApp;
    private TableView<TransactionData> table;

    public TransactionsView(LibrarySystemMain app) {
        this.mainApp = app;
    }

    public Node getViewContent() {
        VBox content = new VBox(25);
        content.setPadding(AppConstants.PADDING_30);
        content.setStyle(AppConstants.PAGE_BG_STYLE);

        Text mainTitle = new Text("Transactions Management");
        mainTitle.setFont(AppConstants.TITLE_LARGE);
        
        table = new TableView<>();
        setupColumns();
        loadDataFromDatabase();

        VBox.setVgrow(table, Priority.ALWAYS);
        content.getChildren().addAll(mainTitle, table);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: #F8FAFC;");
        
        return scrollPane;
    }

    private void setupColumns() {
        TableColumn<TransactionData, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        
        TableColumn<TransactionData, String> bookCol = new TableColumn<>("BOOK");
        bookCol.setCellValueFactory(new PropertyValueFactory<>("book"));
        
        TableColumn<TransactionData, String> userCol = new TableColumn<>("USER");
        userCol.setCellValueFactory(new PropertyValueFactory<>("user"));
        
        TableColumn<TransactionData, String> statusCol = new TableColumn<>("STATUS");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        // Action Column for Update and Delete
        TableColumn<TransactionData, Void> actionCol = new TableColumn<>("ACTIONS");
        actionCol.setCellFactory(param -> new TableCell<>() {
            private final Button editBtn = new Button("Edit");
            private final Button deleteBtn = new Button("Delete");
            private final HBox pane = new HBox(10, editBtn, deleteBtn);

            {
                editBtn.setStyle("-fx-background-color: #1E63D1; -fx-text-fill: white; -fx-cursor: hand; -fx-font-weight: bold;");
                deleteBtn.setStyle("-fx-background-color: #DC2626; -fx-text-fill: white; -fx-cursor: hand; -fx-font-weight: bold;");
                pane.setAlignment(Pos.CENTER);
                
                editBtn.setOnAction(e -> {
                    TransactionData data = getTableView().getItems().get(getIndex());
                    showUpdateDialog(data);
                });

                deleteBtn.setOnAction(e -> {
                    TransactionData data = getTableView().getItems().get(getIndex());
                    handleDelete(data);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
        
        table.getColumns().addAll(idCol, bookCol, userCol, statusCol, actionCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    // --- CRUD: UPDATE OPERATION ---
    private void showUpdateDialog(TransactionData data) {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Update Transaction");
        dialog.setHeaderText("Updating Status for Transaction ID: " + data.getId());

        ButtonType updateButtonType = new ButtonType("Save Changes", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(updateButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setPadding(new Insets(20, 150, 10, 10));

        ComboBox<String> statusCombo = new ComboBox<>();
        statusCombo.getItems().addAll("Issued", "Returned", "Overdue");
        statusCombo.setValue(data.getStatus());
        statusCombo.setPrefWidth(200);

        grid.add(new Label("Current Book:"), 0, 0);
        grid.add(new Text(data.getBook()), 1, 0);
        grid.add(new Label("New Status:"), 0, 1);
        grid.add(statusCombo, 1, 1);

        dialog.getDialogPane().setContent(grid);

        dialog.showAndWait().ifPresent(response -> {
            if (response == updateButtonType) {
                String sql = "UPDATE transactions SET status = ? WHERE id = ?";
                try (Connection conn = DatabaseConnection.getConnection();
                     PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, statusCombo.getValue());
                    pstmt.setString(2, data.getId());
                    
                    int affectedRows = pstmt.executeUpdate();
                    if (affectedRows > 0) {
                        loadDataFromDatabase();
                    }
                } catch (SQLException e) {
                    showError("Database Error", "Could not update transaction: " + e.getMessage());
                }
            }
        });
    }

    // --- CRUD: DELETE OPERATION ---
    private void handleDelete(TransactionData data) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Deletion");
        alert.setHeaderText("Delete Transaction Record?");
        alert.setContentText("Are you sure you want to delete the record for '" + data.getBook() + "'? This action cannot be undone.");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                String sql = "DELETE FROM transactions WHERE id = ?";
                try (Connection conn = DatabaseConnection.getConnection();
                     PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, data.getId());
                    pstmt.executeUpdate();
                    loadDataFromDatabase();
                } catch (SQLException e) {
                    showError("Database Error", "Could not delete record: " + e.getMessage());
                }
            }
        });
    }

    private void loadDataFromDatabase() {
        ObservableList<TransactionData> dataList = FXCollections.observableArrayList();
        String sql = "SELECT * FROM transactions";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                dataList.add(new TransactionData(
                    rs.getString("id"), 
                    rs.getString("book_title"),
                    rs.getString("user_name"), 
                    rs.getString("due_date"),
                    rs.getString("status")
                ));
            }
            table.setItems(dataList);
        } catch (SQLException e) {
            showError("Data Load Error", "Failed to fetch transactions from database.");
        }
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static class TransactionData {
        private String id, book, user, date, status;
        public TransactionData(String i, String b, String u, String d, String s) {
            this.id = i; this.book = b; this.user = u; this.date = d; this.status = s;
        }
        public String getId() { return id; }
        public String getBook() { return book; }
        public String getUser() { return user; }
        public String getDate() { return date; }
        public String getStatus() { return status; }
    }
}