package com.example.minesweeper;

import com.example.minesweeper.model.Board;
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

        Board board = new Board();

        Scene scene = new Scene(board.getBoardView());
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
