package com.example.minesweeper;

public class Square {

    private boolean hasMine;
    private boolean isFlagged;
    private boolean isRevealed;
    private int nearbyMines;
    private int row;
    private int column;

    public Square() {
        hasMine = false;
        isFlagged = false;
        isRevealed = false;
        nearbyMines = 0;
        row = 0;
        column = 0;
    }

    public boolean hasMine() {
        return hasMine;
    }

    public void setHasMine(boolean hasMine) {
        this.hasMine = hasMine;
    }

    public boolean isFlagged() {
        return isFlagged;
    }

    public void setFlagged(boolean flagged) {
        isFlagged = flagged;
    }

    public boolean isRevealed() {
        return isRevealed;
    }

    public void setRevealed(boolean revealed) {
        isRevealed = revealed;
    }

    public int getNearbyMines() {
        return nearbyMines;
    }

    public void setNearbyMines(int nearbyMines) {
        this.nearbyMines = nearbyMines;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    public boolean toggleFlag() {
        if (!isRevealed) {
            isFlagged = !isFlagged;
            return true;
        }
        return false;
    }
}
