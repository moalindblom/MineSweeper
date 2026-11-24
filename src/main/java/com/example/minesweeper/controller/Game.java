package com.example.minesweeper.controller;

import com.example.minesweeper.model.Board;
import com.example.minesweeper.view.GameView;

public class Game {

//    Hanterar input från användaren
//    Registrerar vilken knapp som användaren klickade på och:
//    - Anropar rätt metod i Board
//    - Skickar information till GameView som uppdaterar knappens utseende

    private Board board;
    private GameView gameView;

    public Game(Board board, GameView gameView) {
        this.board = board;
        this.gameView = gameView;
    }

    public void handleRightMouseClick(){

    }

    public void handleLeftMouseClick(){

    }
}
