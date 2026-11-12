package com.example.minesweeper;

public class Square {

    private boolean hasMine;
    private boolean isFlagged;
    private boolean isRevealed;
    private int adjacentSquares;

    public Square(){
        hasMine = false;
        isFlagged = false;
        isRevealed = false;
        adjacentSquares = 0;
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

    public int getAdjacentSquares() {
        return adjacentSquares;
    }

    public void setAdjacentSquares(int adjacentSquares) {
        this.adjacentSquares = adjacentSquares;
    }
}
