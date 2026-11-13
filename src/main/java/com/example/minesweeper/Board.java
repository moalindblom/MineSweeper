package com.example.minesweeper;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class Board {

    private final Button[][] buttons = new Button[10][10];

    public GridPane buildBoard() {
        GridPane layout = new GridPane();
        layout.setPadding(new Insets(10));
        layout.setHgap(5);
        layout.setVgap(5);

        for (int row = 0; row < buttons.length; row++) {
            for (int column = 0; column < buttons.length; column++) {
                Button button = new Button();
                buttons[row][column] = button;
                GridPane.setConstraints(button, column, row);
                button.setMinSize(40, 40);
                layout.getChildren().add(button);
            }
        } return layout;
    }
}
