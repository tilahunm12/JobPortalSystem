package com.jobportal;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Main JavaFX Application for the Job Portal System.
 * Provides the GUI entry point and window initialization.
 */
public class JobPortalApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Create main layout
            VBox root = new VBox();
            root.setPadding(new Insets(20));
            root.setSpacing(15);
            root.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 12px;");

            // Title label
            Label titleLabel = new Label("Job Portal System");
            titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

            // Status label
            Label statusLabel = new Label("Welcome to the Job Portal System");
            statusLabel.setStyle("-fx-font-size: 14px;");

            // Sample buttons for different modules
            Button viewJobsBtn = new Button("View Jobs");
            viewJobsBtn.setPrefWidth(200);
            viewJobsBtn.setOnAction(e -> statusLabel.setText("View Jobs clicked"));

            Button viewEmployersBtn = new Button("View Employers");
            viewEmployersBtn.setPrefWidth(200);
            viewEmployersBtn.setOnAction(e -> statusLabel.setText("View Employers clicked"));

            Button viewUsersBtn = new Button("View Users");
            viewUsersBtn.setPrefWidth(200);
            viewUsersBtn.setOnAction(e -> statusLabel.setText("View Users clicked"));

            Button exitBtn = new Button("Exit");
            exitBtn.setPrefWidth(200);
            exitBtn.setStyle("-fx-text-fill: white; -fx-background-color: #d9534f;");
            exitBtn.setOnAction(e -> primaryStage.close());

            // Add elements to root
            root.getChildren().addAll(
                titleLabel,
                statusLabel,
                viewJobsBtn,
                viewEmployersBtn,
                viewUsersBtn,
                exitBtn
            );

            // Create scene
            Scene scene = new Scene(root, 400, 300);

            // Configure window
            primaryStage.setTitle("Job Portal System");
            primaryStage.setScene(scene);
            primaryStage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
