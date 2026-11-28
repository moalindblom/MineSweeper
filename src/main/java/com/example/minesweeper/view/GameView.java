package com.example.minesweeper.view;

import com.example.minesweeper.model.Tile;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.util.Objects;

public class GameView {

    private final Button[][] buttons = new Button[10][10];

    private final Image hazardIcon = new Image(Objects.requireNonNull(getClass().getResource("/images/hazardIcon.png")).toExternalForm());
    private final Image nukeIcon = new Image(Objects.requireNonNull(getClass().getResource("/images/nukeIcon.png")).toExternalForm());
    private final Image background = new Image(Objects.requireNonNull(getClass().getResource("/images/background.png")).toExternalForm());
    private final Image victory = new Image(Objects.requireNonNull(getClass().getResource("/images/victory.png")).toExternalForm());
    private final Image gameOver = new Image(Objects.requireNonNull(getClass().getResource("/images/gameOver.png")).toExternalForm());

    private final Font counterFont = Font.loadFont(Objects.requireNonNull(getClass().getResource("/fonts/DSEG7Classic-Regular.ttf")).toExternalForm(), 27);

    private final Text minesLeftCounter = new Text();
    private int numberOfMinesLeft = 10;

    private final ButtonType newGameButton = new ButtonType("New game");
    private final ButtonType exitButton = new ButtonType("Exit");
    private final Alert alert = new Alert(Alert.AlertType.INFORMATION);

    public Button getButton(int row, int column) {
        return buttons[row][column];
    }

    public void buttonStyle(Button button) {
        button.setMinSize(40, 39);
        button.setMaxSize(40, 39);
        button.setStyle("-fx-background-color: linear-gradient(to bottom, " +
                "#718A98 0%, " +
                "#526D7C 50%, " +
                "#3E5665 100%);" +
                "-fx-border-color: #354A56;" +
                "-fx-border-width: 1;" +
                "-fx-background-radius: 0;" +
                "-fx-border-radius: 0;");
    }

    public void revealedButtonStyle(Button button) {
        button.setStyle("-fx-background-radius: 0;" +
                "-fx-background-color: rgba(255, 255, 255, 0.65);" +
                "-fx-border-color: white;" +
                "-fx-border-radius: 0;");
    }

    public void showMineCounter() {
        minesLeftCounter.setText(String.format("%03d", numberOfMinesLeft));
        minesLeftCounter.setFont(counterFont);
        minesLeftCounter.setFill(Color.web("#D6B64C"));
    }

    public StackPane getGameView() {
        ImageView backgroundView = new ImageView(background);
        backgroundView.setFitWidth(1000);
        backgroundView.setFitHeight(500);
        backgroundView.setPreserveRatio(true);

        GridPane board = buildBoard();
        board.setMaxSize(
                javafx.scene.layout.Region.USE_PREF_SIZE,
                javafx.scene.layout.Region.USE_PREF_SIZE);

        showMineCounter();

        StackPane stackPane = new StackPane(backgroundView, board, minesLeftCounter);

        StackPane.setAlignment(board, Pos.CENTER_RIGHT);
        StackPane.setMargin(board, new Insets(0, 42, -3, 0));

        StackPane.setAlignment(minesLeftCounter, Pos.TOP_LEFT);
        StackPane.setMargin(minesLeftCounter, new Insets(60, 0, 0, 410));

        return stackPane;
    }

    public GridPane buildBoard() {
        GridPane gridPane = new GridPane();

        gridPane.setPadding(new Insets(10));
        for (int row = 0; row < buttons.length; row++) {
            for (int column = 0; column < buttons[row].length; column++) {
                Button button = new Button();
                buttons[row][column] = button;
                buttonStyle(button);

                gridPane.add(button, column, row);
            }
        }
        return gridPane;
    }

    public void updateButtonAppearance(Tile tile) {
        Button button = buttons[tile.getRow()][tile.getColumn()];
        buttonStyle(button);

        ImageView showHazardIcon = new ImageView(hazardIcon);
        showHazardIcon.setPreserveRatio(false);
        showHazardIcon.setFitWidth(30);
        showHazardIcon.setFitHeight(30);

        ImageView showNukeIcon = new ImageView(nukeIcon);
        showNukeIcon.setPreserveRatio(false);
        showNukeIcon.setFitWidth(30);
        showNukeIcon.setFitHeight(30);

        button.setGraphic(null);
        button.setText("");

        if (tile.isFlagged() && !tile.isRevealed()) {
            button.setGraphic(showHazardIcon);

        } else if (tile.isRevealed() && tile.hasMine()) {
            button.setGraphic(showNukeIcon);
            button.setStyle("-fx-background-color: transparent;" +
                    "-fx-border-color: white;" +
                    "-fx-border-radius: 0;");

        } else if (tile.isRevealed() && tile.getNearbyMines() > 0) {
            button.setText(String.valueOf(tile.getNearbyMines()));
            button.setFont(Font.font("Courier new", 18));
            revealedButtonStyle(button);

        } else if (tile.isRevealed()) {
            revealedButtonStyle(button);
        }
    }

    public void updateMinesLeftCounter(Tile tile) {
        if (tile.isFlagged()) {
            numberOfMinesLeft--;
        } else {
            numberOfMinesLeft++;
        }
        showMineCounter();
    }

    public boolean showVictory() {
        alert.setTitle(null);
        alert.setHeaderText(null);
        alert.setContentText(null);
        alert.setGraphic(null);

        ImageView victoryView = new ImageView(victory);
        victoryView.setFitWidth(600);
        victoryView.setPreserveRatio(true);
        alert.getDialogPane().setContent(victoryView);

        alert.getButtonTypes().setAll(newGameButton, exitButton);

        styleAlert();
        return alert.showAndWait().orElse(exitButton) == newGameButton;
    }

    public boolean showGameOver() {
        alert.setTitle(null);
        alert.setHeaderText(null);
        alert.setContentText(null);
        alert.setGraphic(null);

        ImageView gameOverView = new ImageView(gameOver);
        gameOverView.setFitWidth(600);
        gameOverView.setPreserveRatio(true);
        alert.getDialogPane().setContent(gameOverView);

        alert.getButtonTypes().setAll(newGameButton, exitButton);

        styleAlert();
        return alert.showAndWait().orElse(exitButton) == newGameButton;
    }

    public void refreshBoard() {
        numberOfMinesLeft = 10;
        showMineCounter();

        for (Button[] value : buttons) {
            for (Button button : value) {
                button.setGraphic(null);
                button.setText("");
                button.setStyle("");
                buttonStyle(button);
            }
        }
    }

    private void styleAlert() {
        alert.getDialogPane().setStyle(
                "-fx-background-color: linear-gradient(to bottom, " +
                        "#718A98 0%, " +
                        "#526D7C 35%, " +
                        "#3E5665 75%, " +
                        "#263640 100%);");

        Button newGame = (Button) alert.getDialogPane().lookupButton(this.newGameButton);
        Button exit = (Button) alert.getDialogPane().lookupButton(this.exitButton);

        newGame.setMinWidth(140);
        newGame.setMinHeight(40);

        newGame.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #E0AC50, #B87526);" +
                        "-fx-text-fill: #252525;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-border-color: #80531D;" +
                        "-fx-border-width: 1;" +
                        "-fx-background-radius: 4;" +
                        "-fx-border-radius: 4;" +
                        "-fx-padding: 8 18 8 18;"
        );

        exit.setMinWidth(140);
        exit.setMinHeight(40);

        exit.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #718A98, #3E5665);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-border-color: #354A56;" +
                        "-fx-border-width: 1;" +
                        "-fx-background-radius: 4;" +
                        "-fx-border-radius: 4;" +
                        "-fx-padding: 8 18 8 18;"
        );
    }
}
