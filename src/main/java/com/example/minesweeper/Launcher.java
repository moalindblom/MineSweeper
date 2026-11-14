package com.example.minesweeper;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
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

        Scene scene = new Scene(board.buildBoard());
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
