package com.eightqueens;

import com.eightqueens.ui.MenuScreen;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        MenuScreen menu = new MenuScreen(stage);
        Scene scene = new Scene(menu.getView(), 600, 400);
        stage.setTitle("Eight Queens Puzzle Game");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
