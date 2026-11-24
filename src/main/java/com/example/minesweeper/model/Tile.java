package com.example.minesweeper.model;

public class Tile {

    // Här ska metoder in för att ersätta setters i syfte att state för en tile bara kan ändras på ett kontrollerat sätt

    private boolean hasMine;
    private boolean isFlagged;
    private boolean isRevealed;
    private int nearbyMines;
    private int row;
    private int column;

    public Tile(int row, int column) {
        this.row = row;
        this.column = column;
        hasMine = false;
        isFlagged = false;
        isRevealed = false;
        nearbyMines = 0;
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

    public int getColumn() {
        return column;
    }

    public void toggleFlag() {
        if (!isRevealed) {
            isFlagged = !isFlagged;
        }
    }

    public void reset(){
        hasMine = false;
        isFlagged = false;
        isRevealed = false;
        nearbyMines = 0;
    }
}
