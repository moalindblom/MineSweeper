package com.example.minesweeper;

import com.example.minesweeper.controller.Game;
import com.example.minesweeper.model.Board;
import com.example.minesweeper.view.GameView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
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
        GameView gameView = new GameView();
        Game game = new Game(board, gameView);

        StackPane stackPane = gameView.getGameView();
        game.handleMouseClick();

        Scene scene = new Scene(stackPane, 1000, 500);
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
