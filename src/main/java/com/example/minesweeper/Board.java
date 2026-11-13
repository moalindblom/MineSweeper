package com.example.minesweeper;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;

public class Board {

    private final Button[][] buttons = new Button[10][10];
    private final Square[][] squares = new Square[10][10];

    public GridPane buildBoard() {
        GridPane layout = new GridPane();
        layout.setPadding(new Insets(10));
        layout.setHgap(5);
        layout.setVgap(5);

        for (int row = 0; row < buttons.length; row++) {
            for (int column = 0; column < buttons[row].length; column++) {
                Button button = new Button();
                buttons[row][column] = button;
                Square square = new Square();
                squares[row][column] = square;
                button.setMinSize(40, 40);
                layout.add(button, column, row);

                button.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.SECONDARY) {
                        if (square.toggleFlag()) {
                            flagSquare(button, square);
                        }
                    }
                });
            }
        } return layout;
    }

    public void flagSquare (Button button, Square square){
        Image icon = new Image("hazardIcon.png");
        ImageView hazardIcon = new ImageView(icon);
        hazardIcon.setFitWidth(40);
        hazardIcon.setFitHeight(40);

        if (square.isFlagged()){
            button.setGraphic(hazardIcon);
        } else {
            button.setGraphic(null);
        }
    }
}
