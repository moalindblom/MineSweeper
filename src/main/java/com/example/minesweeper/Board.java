package com.example.minesweeper;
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

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                Button button = new Button();
                GridPane.setConstraints(button, i, j);
                button.setMinSize(40, 40);
                layout.getChildren().add(button);
            }
        }

        Scene scene = new Scene(layout);
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
