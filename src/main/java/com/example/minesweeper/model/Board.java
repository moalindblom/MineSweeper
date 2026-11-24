package com.example.minesweeper.model;

import javafx.scene.control.Button;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {

    private final Tile[][] tiles = new Tile[10][10];
    private int numberOfMinesLeft = 10;

    private boolean lost = false;

    public Board() {
        for (int row = 0; row < tiles.length; row++) {
            for (int column = 0; column < tiles[row].length; column++) {
                Tile tile = new Tile(row, column);
                tiles[row][column] = tile;
            }
        }
    }

    public Tile getTile(int row, int column){
        return tiles[row][column];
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
                tiles[row][column].placeMine();
                minesPlaced++;
            }
        }
    }

    public void reveal(Tile tile) {
        if (tile.isRevealed() || tile.isFlagged()) {
            return;
        }
        if (tile.hasMine()) {
            lost = true;
        }
        tile.revealTile();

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
        numberOfMinesLeft = 10;
    }
}
