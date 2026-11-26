package com.example.minesweeper.view;

import com.example.minesweeper.model.Tile;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class GameView {

    private final Button[][] buttons = new Button[10][10];
    private final Image flagIcon = new Image("hazardIcon.png");
    private final Image mineIcon = new Image("nukeIcon.png");
    private final Text minesLeftCounter = new Text();
    private int numberOfMinesLeft = 10;

    private final ButtonType newGameButton = new ButtonType("Nytt spel");
    private final ButtonType exitButton = new ButtonType("Avsluta");
    private final Alert alert = new Alert(Alert.AlertType.INFORMATION);

    public Button getButton(int row, int column) {
        return buttons[row][column];
    }

    public VBox getBoardView() {
        minesLeftCounter.setText("Minor kvar: " + numberOfMinesLeft);
        VBox vBox = new VBox(minesLeftCounter, buildBoard());
        vBox.setStyle("-fx-background-color: pink;");
        vBox.setSpacing(10);
        vBox.setPadding(new Insets(10));

        return vBox;
    }

    public GridPane buildBoard() {
        GridPane gridPane = new GridPane();

        gridPane.setStyle("-fx-background-color: gray;");
        gridPane.setPadding(new Insets(10));
        for (int row = 0; row < buttons.length; row++) {
            for (int column = 0; column < buttons[row].length; column++) {
                Button button = new Button();
                buttons[row][column] = button;

                button.setStyle("-fx-background-radius: 0;" +
                        "-fx-background-color: lightgray;" +
                        "-fx-border-color: gray;" +
                        "-fx-border-radius: 0;");
                button.setMinSize(40, 40);

                gridPane.add(button, row, column);
            }
        }
        return gridPane;
    }

    public void updateButtonAppearance(Tile tile) {
        Button button = buttons[tile.getRow()][tile.getColumn()];

        button.setMinSize(40, 40);

        ImageView hazardIcon = new ImageView(flagIcon);
        hazardIcon.setFitWidth(30);
        hazardIcon.setFitHeight(30);

        ImageView nukeIcon = new ImageView(mineIcon);
        nukeIcon.setFitWidth(30);
        nukeIcon.setFitHeight(30);

        button.setGraphic(null);
        button.setText("");
        button.setStyle("-fx-background-radius: 0;" +
                "-fx-background-color: lightgray;" +
                "-fx-border-color: gray;" +
                "-fx-border-radius: 0;");

        if (tile.isFlagged() && !tile.isRevealed()) {
            button.setGraphic(hazardIcon);

        } else if (tile.isRevealed() && tile.hasMine()) {
            button.setGraphic(nukeIcon);
            button.setStyle("-fx-background-color: red;" +
                    "-fx-border-color: gray;" +
                    "-fx-border-radius: 0;");

        } else if (tile.isRevealed() && tile.getNearbyMines() > 0) {
            button.setText(String.valueOf(tile.getNearbyMines()));
            button.setStyle("-fx-background-color: white;" +
                    "-fx-border-color: gray;" +
                    "-fx-border-radius: 0;");

        } else if (tile.isRevealed()) {
            button.setStyle("-fx-background-color: white;" +
                    "-fx-border-color: gray;" +
                    "-fx-border-radius: 0;");
        }
    }

    public void updateMinesLeftCounter(Tile tile) {
        if (tile.isFlagged()) {
            numberOfMinesLeft--;
        } else {
            numberOfMinesLeft++;
        }
        minesLeftCounter.setText("Minor kvar: " + numberOfMinesLeft);
    }

    public boolean showVictory() {
        alert.setTitle("HURRA!");
        alert.setHeaderText("Du vann!");
        alert.setContentText("Vill du spela igen?");
        alert.getButtonTypes().setAll(newGameButton, exitButton);

        return alert.showAndWait().orElse(exitButton) == newGameButton;
    }

    public boolean showGameOver() {
        alert.setTitle("OJDÅ!");
        alert.setHeaderText("Du klickade på en mina");
        alert.setContentText("Vill du spela igen?");
        alert.getButtonTypes().setAll(newGameButton, exitButton);

        return alert.showAndWait().orElse(exitButton) == newGameButton;
    }

    public void refreshBoard() {
        numberOfMinesLeft = 10;
        minesLeftCounter.setText("Minor kvar: " + numberOfMinesLeft);

        for (Button[] value : buttons) {
            for (Button button : value) {
                button.setGraphic(null);
                button.setText("");
                button.setStyle("-fx-background-radius: 0;" +
                        "-fx-background-color: lightgray;" +
                        "-fx-border-color: gray;" +
                        "-fx-border-radius: 0;");
                button.setMinSize(40, 40);
            }
        }
    }
}
