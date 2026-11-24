package com.example.minesweeper.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {

/*  Här finns representationen av spelplanen
    Ska inte längre innehålla några grafiska delar
    Vad som inte är färdigställt:
    - hasWon()
    - gameOver()
 */

    private final Tile[][] tiles = new Tile[10][10];
    private boolean firstClick = true;
    private int numberOfMinesLeft = 10;

    private boolean won = false;
    private boolean lost = false;

    public Board() {
        for (int row = 0; row < tiles.length; row++) {
            for (int column = 0; column < tiles[row].length; column++) {
                Tile tile = new Tile(row, column);
                tiles[row][column] = tile;
            }
        }
    }

    public void placeMines(int firstRow, int firstColumn) {
        int numberOfMines = 10;
        int minesPlaced = 0;
        Random random = new Random();

        while (minesPlaced < numberOfMines) {
            int row = random.nextInt(tiles.length);
            int column = random.nextInt(tiles[row].length);

            if (row == firstRow && column == firstColumn) {
                continue;
            }

            if (!tiles[row][column].hasMine()) {
                tiles[row][column].setHasMine(true);
                minesPlaced++;
            }
        }
    }

    public void reveal(Tile tile) {
        if (tile.isRevealed() || tile.isFlagged()) {
            return;
        }
        tile.setRevealed(true);

        if (tile.hasMine()) {
            lost = true;
        }
        if (tile.getNearbyMines() == 0) {
            List<Tile> adjacentTiles =
                    getAdjacentTiles(tile.getRow(), tile.getColumn());

            for (Tile adjacent : adjacentTiles) {
                reveal(adjacent);
            }
        }
    }

    public List<Tile> getAdjacentTiles(int row, int column) {
        List<Tile> adjacentTiles = new ArrayList<>();

        for (int adjacentRow = row - 1; adjacentRow <= row + 1; adjacentRow++) {
            for (int adjacentColumn = column - 1; adjacentColumn <= column + 1; adjacentColumn++) {
                if (adjacentRow == row && adjacentColumn == column) {
                    continue;
                }
                if (adjacentRow >= 0 && adjacentRow < tiles.length && adjacentColumn >= 0 && adjacentColumn < tiles[adjacentRow].length) {
                    adjacentTiles.add(tiles[adjacentRow][adjacentColumn]);
                }
            }
        }
        return adjacentTiles;
    }

    public void calculateNearbyMines() {
        for (int row = 0; row < tiles.length; row++) {
            for (int column = 0; column < tiles[row].length; column++) {

                int nearbyMineCount = 0;

                for (Tile adjacentTile : getAdjacentTiles(row, column)) {
                    if (adjacentTile.hasMine()) {
                        nearbyMineCount++;
                    }
                }
                tiles[row][column].setNearbyMines(nearbyMineCount);
            }
        }
    }

    public boolean hasWon() {
        for (int row = 0; row < tiles.length; row++) {
            for (int column = 0; column < tiles[row].length; column++) {

                Tile tile = tiles[row][column];

                if (!tile.hasMine() && !tile.isRevealed()) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean gameOver() {
        return lost;
    }

    public void newGame() {
        for (int row = 0; row < tiles.length; row++) {
            for (int column = 0; column < tiles[row].length; column++) {
                tiles[row][column].reset();
            }
        }
        firstClick = true;
        numberOfMinesLeft = 10;
    }
}
