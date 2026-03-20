package application;

import javafx.geometry.Insets;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class AppConstants {
    // Primary Colors from the image
    public static final Color PRIMARY_BLUE = Color.web("#1E63D1");
    public static final String TEXT_BLACK_HEX = "#0F172A";
    public static final String TEXT_GRAY_HEX = "#64748B";

    // UI Layout constants
    public static final Insets PADDING_30 = new Insets(30);
    public static final CornerRadii FORM_CORNERS = new CornerRadii(10);

    // Fonts for different header and label levels
    public static final Font TITLE_LARGE = Font.font("Arial", FontWeight.BOLD, 26);
    public static final Font TITLE_BOLD_18 = Font.font("Arial", FontWeight.BOLD, 18);
    public static final Font LABEL_FONT_9 = Font.font("Arial", FontWeight.BOLD, 9);
    public static final Font TABLE_CELL_BOLD = Font.font("Arial", FontWeight.BOLD, 12);
    public static final Font TABLE_CELL_NORMAL = Font.font("Arial", FontWeight.NORMAL, 12);

    // CSS styling strings (inline) for main containers and elements

    // Global background for the main page area
    public static final String PAGE_BG_STYLE = 
        "-fx-background-color: #F8FAFC;";

    // Drop shadow effect for cards and main form panel
    public static final String SHADOW_EFFECT = 
        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.05), 10, 0, 0, 5);";

    // Style for the main white container panels
    public static final String PANEL_CONTAINER_STYLE = 
        "-fx-background-color: white; " +
        "-fx-border-color: #E2E8F0; " + // Thin light grey border
        "-fx-border-width: 1px; " +
        "-fx-border-radius: 12px; " +
        "-fx-background-radius: 12px; " +
        SHADOW_EFFECT;

    // Standard styling for blue buttons (e.g., login or "Issue New Book")
    public static final String BLUE_BUTTON_STYLE = 
        "-fx-background-color: #1E63D1; " +
        "-fx-text-fill: white; " +
        "-fx-font-weight: bold; " +
        "-fx-border-radius: 5px; " +
        "-fx-background-radius: 5px; " +
        "-fx-padding: 10px 15px; " +
        "-fx-font-size: 13px; -fx-cursor: hand;";

    // Styling for input fields (Text, Password)
    public static final String FIELD_STYLE = 
        "-fx-background-color: white; " +
        "-fx-border-color: #E2E8F0; " +
        "-fx-border-radius: 5px; " +
        "-fx-padding: 10px;";

    // Status Badge Base Style
    private static final String BADGE_BASE = 
        "-fx-padding: 3 8; -fx-background-radius: 20; -fx-font-size: 10px; -fx-font-weight: bold;";

    // Specific colors for the table status column
    public static final String BADGE_ISSUED = BADGE_BASE +
        "-fx-background-color: #FEF3C7; -fx-text-fill: #D97706;"; // Yellow/Amber
    public static final String BADGE_RETURNED = BADGE_BASE +
        "-fx-background-color: #D1FAE5; -fx-text-fill: #059669;"; // Green
    public static final String BADGE_OVERDUE = BADGE_BASE +
        "-fx-background-color: #FEE2E2; -fx-text-fill: #DC2626;"; // Red
}