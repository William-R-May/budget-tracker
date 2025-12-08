package com.willi.budget;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/**
 * Simple JavaFX GUI for a Food Pantry Management System.
 * - Add Item -> appends "Item added: ..." to the output area
 * - Add Recipient -> appends "Recipient added: ..." to the output area
 *
 * Keep this in the default package to avoid editing your existing classes.
 */
public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Root layout
        BorderPane root = new BorderPane();

        // Top: title
        Label title = new Label("Food Pantry Management System");
        title.setStyle("-fx-font-size: 18px; -fx-padding: 10px;");
        root.setTop(title);

        // Center: inputs and buttons
        VBox centerBox = new VBox(12);
        centerBox.setStyle("-fx-padding: 12px;");

        // Item input row
        TextField itemField = new TextField();
        itemField.setPromptText("Enter donated item");
        Button addItemBtn = new Button("Add Item");
        HBox itemRow = new HBox(8, itemField, addItemBtn);

        // Recipient input row
        TextField recipientField = new TextField();
        recipientField.setPromptText("Enter recipient name");
        Button addRecipientBtn = new Button("Add Recipient");
        HBox recipientRow = new HBox(8, recipientField, addRecipientBtn);

        centerBox.getChildren().addAll(itemRow, recipientRow);
        root.setCenter(centerBox);

        // Bottom: output area (read-only)
        TextArea outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefRowCount(8);
        root.setBottom(outputArea);

        // Event 1: Add Item -> append to output and clear
        addItemBtn.setOnAction(e -> {
            String item = itemField.getText().trim();
            if (!item.isEmpty()) {
                outputArea.appendText("Item added: " + item + "\n");
                itemField.clear();
            } else {
                outputArea.appendText("Add Item: (no text entered)\n");
            }
        });

        // Event 2: Add Recipient -> append to output and clear
        addRecipientBtn.setOnAction(e -> {
            String recipient = recipientField.getText().trim();
            if (!recipient.isEmpty()) {
                outputArea.appendText("Recipient added: " + recipient + "\n");
                recipientField.clear();
            } else {
                outputArea.appendText("Add Recipient: (no text entered)\n");
            }
        });

        // Scene setup
        Scene scene = new Scene(root, 520, 380);
        primaryStage.setTitle("Pantry System GUI");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

