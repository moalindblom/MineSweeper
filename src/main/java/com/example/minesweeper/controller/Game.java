package com.example.minesweeper.controller;

import com.example.minesweeper.model.Board;
import com.example.minesweeper.model.Tile;
import com.example.minesweeper.view.GameView;
import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;

public class Game {

    private Board board;
    private GameView gameView;
    private boolean firstClick = true;

    public Game(Board board, GameView gameView) {
        this.board = board;
        this.gameView = gameView;
    }

    public void handleRightMouseClick(int row, int column) {
        Button button = new Button();
        Tile tile = board.getTile(row, column);
        button.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.SECONDARY) {
                tile.toggleFlag();
            }
        });
    }

    public void handleLeftMouseClick(int row, int column) {
        Button button = new Button();
        button.setOnMouseClicked(event -> {
            Tile tile = board.getTile(row, column);

            if (event.getButton() == MouseButton.PRIMARY) {
                if (firstClick) {
                    board.placeMines(row, column);
                    board.calculateNearbyMines();
                    firstClick = false;
                }
                board.reveal(tile);
                gameView.updateButtonAppearance(tile);
            }
        });
    }
}
