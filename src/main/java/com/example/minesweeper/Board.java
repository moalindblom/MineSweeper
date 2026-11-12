package com.example.minesweeper;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Board {

    private final Stage primaryStage;

    public Board(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void printBoard(){
        GridPane layout = new GridPane();
        layout.setPadding(new Insets(10));
        layout.setHgap(5);
        layout.setVgap(5);

        Button[][] buttons = new Button[10][10];
        Square[][] squares = new Square[10][10];

        for (int row = 0; row < buttons.length; row++) {
            for (int column = 0; column < buttons.length; column++) {
                Button button = new Button();
                buttons[row][column] = button;
                Square square = new Square();
                squares[row][column] = square;
                GridPane.setConstraints(button, column, row);
                button.setMinSize(40, 40);
                layout.getChildren().add(button);
            }
        }

        Scene scene = new Scene(layout);
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
