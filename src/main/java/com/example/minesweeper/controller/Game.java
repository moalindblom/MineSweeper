package com.example.minesweeper.controller;

import com.example.minesweeper.model.Board;
import com.example.minesweeper.model.Tile;
import com.example.minesweeper.view.GameView;
import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;

public class Game {

    private final Board board;
    private final GameView gameView;
    private boolean firstClick = true;

    public Game(Board board, GameView gameView) {
        this.board = board;
        this.gameView = gameView;
    }

    public void handleMouseClick() {
        for (int row = 0; row < 10; row++) {
            for (int column = 0; column < 10; column++) {

                Button button = gameView.getButton(row, column);

                final int firstRow = row;
                final int firstColumn = column;

                button.setOnMouseClicked(event -> {
                    Tile tile = board.getTile(firstRow, firstColumn);

                    if (event.getButton() == MouseButton.PRIMARY) {
                        if (firstClick) {
                            board.placeMines(firstRow, firstColumn);
                            board.calculateNearbyMines();
                            firstClick = false;
                        }
                        board.reveal(tile);

                        for (int r = 0; r < 10; r++) {
                            for (int c = 0; c < 10; c++) {
                                Tile currentTile = board.getTile(r, c);
                                gameView.updateButtonAppearance(currentTile);
                            }
                        }

                        boolean playAgain = false;

                        if (board.gameOver()) {
                            playAgain = gameView.showGameOver();
                        } else if (board.hasWon()) {
                            playAgain = gameView.showVictory();
                        }

                        if (board.gameOver() || board.hasWon()) {
                            if (playAgain) {
                                board.newGame();
                                firstClick = true;
                                gameView.refreshBoard();
                            } else
                                System.exit(0);
                        }

                    } else if (event.getButton() == MouseButton.SECONDARY) {
                        if (!tile.isRevealed()) {
                            tile.toggleFlag();
                            gameView.updateMinesLeftCounter(tile);
                            gameView.updateButtonAppearance(tile);
                        }
                    }
                });
            }
        }
    }
}
