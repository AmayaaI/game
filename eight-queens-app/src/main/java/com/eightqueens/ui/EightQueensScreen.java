package com.eightqueens.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class EightQueensScreen {

    private static final int SIZE = 8;
    private Button[][] cells = new Button[SIZE][SIZE];
    private int[] board = new int[SIZE];  // row → col (or -1 if empty)

    private VBox root;

    public EightQueensScreen(Stage stage) {
        root = new VBox();
        root.setAlignment(Pos.CENTER);
        root.setSpacing(10);
        root.setPadding(new Insets(15));

        Label title = new Label("Eight Queens Puzzle");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        GridPane grid = createChessBoard();

        // Control Area
        TextField playerName = new TextField();
        playerName.setPromptText("Enter your name");

        Button checkBtn = new Button("Check Validity");
        Button submitBtn = new Button("Submit Solution");
        Button backBtn = new Button("Back to Menu");

        TextArea output = new TextArea();
        output.setPrefHeight(150);
        output.setEditable(false);

        // --- BUTTON ACTIONS ---
        checkBtn.setOnAction(e -> {
            if (isFullSolution()) {
                if (isSolutionValid()) {
                    output.setText("✔ Valid Solution! All queens are safe.");
                } else {
                    output.setText("✘ Invalid solution.\nSome queens can attack each other.");
                }
            } else {
                output.setText("You must place 8 queens first!");
            }
        });

     submitBtn.setOnAction(e -> {
    if (playerName.getText().trim().isEmpty()) {
        output.setText("Enter player name first!");
        return;
    }

    if (!isFullSolution()) {
        output.setText("You must place all 8 queens!");
        return;
    }

    if (!isSolutionValid()) {
        output.setText("Cannot submit — solution is incorrect.");
        return;
    }

    // --- SAVE TO DATABASE ---
    String solution = com.eightqueens.db.SolutionDAO.boardToString(board);
    int timeTaken = 1234; // Replace with actual timing if needed

    // Use the correct DAO method
    com.eightqueens.db.SolutionDAO.savePlayerAndSolution(playerName.getText(), solution, timeTaken);

    output.setText("✔ Solution saved for player: " + playerName.getText());
});



        backBtn.setOnAction(e -> {
            MenuScreen menu = new MenuScreen(stage);
            stage.getScene().setRoot(menu.getView());
        });

        VBox rightPanel = new VBox(10, playerName, checkBtn, submitBtn, backBtn, output);
        rightPanel.setAlignment(Pos.TOP_CENTER);
        rightPanel.setPrefWidth(300);

        HBox gameLayout = new HBox(20, grid, rightPanel);
        gameLayout.setAlignment(Pos.CENTER);

        root.getChildren().addAll(title, gameLayout);
    }

    public VBox getView() {
        return root;
    }

    // ------------------ CHESS BOARD -----------------------
private GridPane createChessBoard() {
    GridPane grid = new GridPane();
    grid.setAlignment(Pos.CENTER);

    // initialize board
    for (int i = 0; i < SIZE; i++) board[i] = -1;

    for (int row = 0; row < SIZE; row++) {
        for (int col = 0; col < SIZE; col++) {

            Button cell = new Button();
            cell.setPrefSize(60, 60);
            cell.setMinSize(60, 60);
            cell.setMaxSize(60, 60);

            // --- FIXED: calculate isWhite BEFORE using it ---
            boolean isWhite = (row + col) % 2 == 0;

            cell.setStyle(
                "-fx-background-color: " + (isWhite ? "#f0d9b5;" : "#b58863;") +
                "-fx-font-size: 32px;" +
                "-fx-padding: 0;" +
                "-fx-alignment: center;" +
                "-fx-background-insets: 0;" +
                "-fx-background-radius: 0;"
            );

            final int r = row;
            final int c = col;
            cell.setOnAction(e -> handleCellClick(r, c));

            cells[row][col] = cell;
            grid.add(cell, col, row);
        }
    }

    return grid;
}


    // ---------------- HANDLE CELL CLICK -------------------
    private void handleCellClick(int row, int col) {
        if (board[row] == col) {
            // Remove queen
            board[row] = -1;
            cells[row][col].setText("");
            return;
        }

        // Remove previously placed queen in this row
        if (board[row] != -1) {
            int prevCol = board[row];
            cells[row][prevCol].setText("");
        }

        // Place new queen
        board[row] = col;
       cells[row][col].setFont(Font.font("Segoe UI Symbol", 32));
cells[row][col].setText("♛");
cells[row][col].setPadding(Insets.EMPTY);

    }

    // ---------------- VALIDATION --------------------------
    private boolean isFullSolution() {
        int count = 0;
        for (int col : board)
            if (col != -1) count++;
        return count == SIZE;
    }

    private boolean isSolutionValid() {
        for (int r1 = 0; r1 < SIZE; r1++) {
            for (int r2 = r1 + 1; r2 < SIZE; r2++) {

                int c1 = board[r1];
                int c2 = board[r2];

                if (c1 == c2) return false;
                if (Math.abs(r1 - r2) == Math.abs(c1 - c2)) return false;
            }
        }
        return true;
    }
}
