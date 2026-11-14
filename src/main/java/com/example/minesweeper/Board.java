package com.example.minesweeper;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;

import java.util.Random;

public class Board {

    private final Button[][] buttons = new Button[10][10];
    private final Square[][] squares = new Square[10][10];

    public GridPane buildBoard() {
        GridPane layout = new GridPane();
        layout.setStyle("-fx-background-color: gray;");
        layout.setPadding(new Insets(10));

        for (int row = 0; row < buttons.length; row++) {
            for (int column = 0; column < buttons[row].length; column++) {
                Button button = new Button();
                button.setStyle("-fx-background-radius: 0;" +
                        "-fx-background-color: lightgray;" +
                        "-fx-border-color: gray;" +
                        "-fx-border-radius: 0;");
                button.setMinSize(40, 40);

                buttons[row][column] = button;
                Square square = new Square();
                squares[row][column] = square;
                layout.add(button, column, row);

                button.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.SECONDARY) {
                        if (square.toggleFlag()) {
                            flagSquare(button, square);
                        }
                    }
                });
            }
        }
        return layout;
    }

    private void flagSquare(Button button, Square square) {
        Image icon = new Image("hazardIcon.png");
        ImageView hazardIcon = new ImageView(icon);
        hazardIcon.setFitWidth(40);
        hazardIcon.setFitHeight(40);

        if (square.isFlagged()) {
            button.setGraphic(hazardIcon);
        } else {
            button.setGraphic(null);
        }
    }

    private void placeMines() {
        int numberOfMines = 10;
        int minesPlaced = 0;

        Random random = new Random();

        while (minesPlaced < numberOfMines) {
            int row = random.nextInt(squares.length);
            int column = random.nextInt(squares[row].length);

            if (!squares[row][column].hasMine()) {
                squares[row][column].setHasMine(true);
                minesPlaced++;
            }
        }
    }
}
