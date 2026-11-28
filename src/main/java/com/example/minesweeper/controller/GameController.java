package com.example.minesweeper.controller;

import com.example.minesweeper.model.Board;
import com.example.minesweeper.model.Tile;
import com.example.minesweeper.view.GameView;
import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;

public class GameController {

    private final Board board;
    private final GameView gameView;
    private boolean firstClick = true;

    public GameController(Board board, GameView gameView) {
        this.board = board;
        this.gameView = gameView;
    }

    public void handleTileClick() {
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

                        for (int currentRow = 0; currentRow < 10; currentRow++) {
                            for (int currentColumn = 0; currentColumn < 10; currentColumn++) {
                                Tile currentTile = board.getTile(currentRow, currentColumn);
                                gameView.updateTileButton(currentTile);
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
                            gameView.updateRemainingMines(tile);
                            gameView.updateTileButton(tile);
                        }
                    }
                });
            }
        }
    }
}
