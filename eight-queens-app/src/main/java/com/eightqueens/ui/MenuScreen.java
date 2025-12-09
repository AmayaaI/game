package com.eightqueens.ui;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MenuScreen {

    private VBox root;

    public MenuScreen(Stage stage) {
        root = new VBox(20);
        root.setAlignment(Pos.CENTER);

        Button startBtn = new Button("Start Eight Queens Puzzle");
        Button viewBtn = new Button("View Solutions");

        startBtn.setOnAction(e -> {
            EightQueensScreen gameScreen = new EightQueensScreen(stage);
            stage.getScene().setRoot(gameScreen.getView());
        });

        viewBtn.setOnAction(e -> {
            System.out.println("View solutions clicked (DB feature coming soon)");
        });

        root.getChildren().addAll(startBtn, viewBtn);
    }

    public VBox getView() {
        return root;
    }
}
