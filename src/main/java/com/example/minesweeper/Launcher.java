package com.example.minesweeper;

import javafx.application.Application;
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

        Board game = new Board(primaryStage);
        game.printBoard();
        
    }
}
