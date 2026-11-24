package com.example.minesweeper;

import com.example.minesweeper.model.Board;
import com.example.minesweeper.view.GameView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class Launcher extends Application{
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {

        primaryStage.setResizable(false);
        primaryStage.setTitle("MineSweeper");

        GameView gameView = new GameView();

        Scene scene = new Scene(gameView.getBoardView(), 300, 300);
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
