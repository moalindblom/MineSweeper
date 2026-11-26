package com.example.minesweeper.view;

import com.example.minesweeper.model.Tile;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class GameView {

    private final Button[][] buttons = new Button[10][10];
    private final Image flagIcon = new Image("hazardIcon.png");
    private final Image mineIcon = new Image("nukeIcon.png");
    Text minesLeftCounter = new Text();
    private int numberOfMinesLeft = 10;

    public Button getButton(int row, int column) {
        return buttons[row][column];
    }

    public VBox getBoardView() {
        minesLeftCounter.setText("Minor kvar: " + String.valueOf(numberOfMinesLeft));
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
        minesLeftCounter.setText("Minor kvar: " + String.valueOf(numberOfMinesLeft));
    }

    public void showVictory() {
//      - Alert att spelaren vunnit med val att spela igen eller avsluta
    }

    public void showGameOver() {
//      - Alert att spelaren förlorat med val att spela igen eller avsluta
    }

    public void refreshBoard() {
//      - Återställer spelplanens grafik vid anrop av newGame();
    }
}
