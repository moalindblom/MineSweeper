package com.example.minesweeper.model;

import com.example.minesweeper.view.GameView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

public class Board {

    private final Button[][] buttons = new Button[10][10];
    private final Tile[][] tiles = new Tile[10][10];
    private boolean firstClick = true;
    private boolean won = false;
    private boolean lost = false;


    private int numberOfMinesLeft = 10;
    Text text = new Text();
    VBox vbox = new VBox(text, buildBoard());

    private final Image flagIcon = new Image("hazardIcon.png");
    private final Image image = new Image("nukeIcon.png");

    public VBox getBoardView() {
        text.setText("Minor kvar: " + String.valueOf(numberOfMinesLeft));
        vbox.setStyle("-fx-background-color: pink;");
        vbox.setSpacing(10);
        vbox.setPadding(new Insets(10));
        return vbox;
    }

    public GridPane buildBoard() {
        GridPane board = new GridPane();
        board.setStyle("-fx-background-color: gray;");
        board.setPadding(new Insets(10));
        for (int row = 0; row < buttons.length; row++) {
            for (int column = 0; column < buttons[row].length; column++) {
                Button button = new Button();
                buttons[row][column] = button;

                button.setStyle("-fx-background-radius: 0;" +
                        "-fx-background-color: lightgray;" +
                        "-fx-border-color: gray;" +
                        "-fx-border-radius: 0;");
                button.setMinSize(40, 40);

                Tile tile = new Tile(row, column);
                tiles[row][column] = tile;

                board.add(button, column, row);

                final int firstRow = row;
                final int firstColumn = column;

                button.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.PRIMARY) {
                        if (firstClick) {
                            placeMines(firstRow, firstColumn);
                            calculateNearbyMines();
                            firstClick = false;
                        }
                        if (tile.hasMine()) {
                            gameOver();
                        }
                        reveal(tile);
                        updateButtonAppearance();
                    }

                    if (event.getButton() == MouseButton.SECONDARY) {
                        if (!tile.isRevealed()) {
                            tile.toggleFlag();
                            flagTile(button, tile);
                        }
                    }
                });
            }
        }
        return board;
    }

    public void updateButtonAppearance() {
        for (int row = 0; row < tiles.length; row++) {
            for (int column = 0; column < tiles[row].length; column++) {

                Tile currentTile = tiles[row][column];
                Button currentButton = buttons[row][column];

                if (currentTile.isRevealed()) {
                    currentButton.setStyle("-fx-background-color: white;" +
                            "-fx-border-color: gray;" +
                            "-fx-border-radius: 0;");
                    if (currentTile.getNearbyMines() > 0 && !currentTile.hasMine()) {
                        currentButton.setText(String.valueOf(currentTile.getNearbyMines()));
                    }
                }
                if (currentTile.hasMine() && !currentTile.isFlagged() && currentTile.isRevealed()) {
                    ImageView nukeIcon = new ImageView(image);
                    nukeIcon.setFitWidth(30);
                    nukeIcon.setFitHeight(30);
                    currentButton.setGraphic(nukeIcon);
                    currentButton.setStyle("-fx-background-color: red;" +
                            "-fx-border-color: gray;" +
                            "-fx-border-radius: 0;");
                }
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

    public void flagTile(Button button, Tile tile) {
        if (tile.isFlagged() && !tile.isRevealed()) {
            ImageView hazardIcon = new ImageView(flagIcon);
            hazardIcon.setFitWidth(30);
            hazardIcon.setFitHeight(30);
            button.setGraphic(hazardIcon);
        } else {
            button.setGraphic(null);
        }

        if (tile.isFlagged()) {
            numberOfMinesLeft--;
        } else {
            numberOfMinesLeft++;
        }
        text.setText("Minor kvar: " + String.valueOf(numberOfMinesLeft));
    }

    public void reveal(Tile tile) {
        if (tile.isRevealed() || tile.isFlagged()) {
            return;
        }
        tile.setRevealed(true);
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

    public void hasWon() {
        for (int row = 0; row < tiles.length; row++) {
            for (int column = 0; column < tiles[row].length; column++) {
                if (!tiles[row][column].hasMine()) {
                    won = true;
                }
            }
        }
    }

    public void gameOver() {
        ButtonType newGameButton = new ButtonType("Nytt spel");
        ButtonType exitButton = new ButtonType("Avsluta");

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("GAME OVER!");
        alert.setHeaderText("Du klickade på en mina");
        alert.setContentText("Vill du spela igen?");
        alert.getButtonTypes().setAll(newGameButton, exitButton);

        Optional<ButtonType> option = alert.showAndWait();
        ButtonType choice = option.orElse(exitButton);

        if (choice == newGameButton) {
            newGame();
        } else {
            System.exit(0);
        }
    }

    public void newGame() {
        for (int row = 0; row < tiles.length; row++) {
            for (int column = 0; column < tiles[row].length; column++) {

                tiles[row][column].reset();

                buttons[row][column].setText("");
                buttons[row][column].setGraphic(null);
                buttons[row][column].setStyle("-fx-background-radius: 0;" +
                        "-fx-background-color: lightgray;" +
                        "-fx-border-color: gray;" +
                        "-fx-border-radius: 0;");

            }
        }
        firstClick = true;
        numberOfMinesLeft = 10;
        text.setText("Minor kvar: " + String.valueOf(numberOfMinesLeft));
    }
}
