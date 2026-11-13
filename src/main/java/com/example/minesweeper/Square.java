package com.example.minesweeper;

public class Square {

    private boolean hasMine;
    private boolean isFlagged;
    private boolean isRevealed;
    private int nearbyMines;

    public Square() {
        hasMine = false;
        isFlagged = false;
        isRevealed = false;
        nearbyMines = 0;
    }

    public boolean hasMine() {
        return hasMine;
    }

    public boolean isFlagged() {
        return isFlagged;
    }

    public boolean isRevealed() {
        return isRevealed;
    }

    public int getNearbyMines() {
        return nearbyMines;
    }

    public boolean toggleFlag() {
        if (!isRevealed) {
            isFlagged = !isFlagged;
            return true;
        }
        return false;
    }
}
