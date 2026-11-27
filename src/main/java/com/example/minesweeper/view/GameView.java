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

    private final ButtonType newGameButton = new ButtonType("Nytt spel");
    private final ButtonType exitButton = new ButtonType("Avsluta");
    private final Alert alert = new Alert(Alert.AlertType.INFORMATION);

    public Button getButton(int row, int column) {
        return buttons[row][column];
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

    public VBox getBoardView() {
        showMineCounter();
        VBox vBox = new VBox(minesLeftCounter, buildBoard());
        vBox.setSpacing(10);
        vBox.setPadding(new Insets(10));

        return vBox;
    }

    public GridPane buildBoard() {
        GridPane gridPane = new GridPane();

        gridPane.setPadding(new Insets(10));
        for (int row = 0; row < buttons.length; row++) {
            for (int column = 0; column < buttons[row].length; column++) {
                Button button = new Button();
                buttons[row][column] = button;

                button.setMinSize(40, 39);
                button.setMaxSize(40, 39);

//                button.setStyle("-fx-background-color: #9C5A3C;" +
//                                "-fx-border-color: #4A271A;" +
//                                "-fx-border-width: 1;" +
//                                "-fx-background-radius: 3;" +
//                                "-fx-border-radius: 3;");

                gridPane.add(button, column, row);
            }
        }
        return gridPane;
    }

    public void updateButtonAppearance(Tile tile) {
        Button button = buttons[tile.getRow()][tile.getColumn()];

        button.setMinSize(40, 39);
        button.setMaxSize(40, 39);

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
//        button.setStyle("-fx-background-color: #526653;" +
//                "-fx-border-color: #34483D;" +
//                "-fx-border-width: 1;" +
//                "-fx-background-radius: 3;" +
//                "-fx-border-radius: 3;");

        if (tile.isFlagged() && !tile.isRevealed()) {
            button.setGraphic(showHazardIcon);

        } else if (tile.isRevealed() && tile.hasMine()) {
            button.setGraphic(showNukeIcon);
            button.setStyle("-fx-background-color: transparent;" +
                    "-fx-border-color: white;" +
                    "-fx-border-radius: 0;");

        } else if (tile.isRevealed() && tile.getNearbyMines() > 0) {
            button.setText(String.valueOf(tile.getNearbyMines()));
            button.setStyle(
                    "-fx-background-radius: 0;" +
                            "-fx-background-color: rgba(255, 255, 255, 0.65);" +
                            "-fx-border-color: white;" +
                            "-fx-border-radius: 0;"
            );

        } else if (tile.isRevealed()) {
            button.setStyle(
                    "-fx-background-radius: 0;" +
                            "-fx-background-color: rgba(255, 255, 255, 0.65);" +
                            "-fx-border-color: white;" +
                            "-fx-border-radius: 0;"
            );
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
        alert.setTitle("HURRA!");
        alert.setHeaderText("Du vann!");
        alert.setContentText("Vill du spela igen?");
        alert.getButtonTypes().setAll(newGameButton, exitButton);

        styleAlert();
        return alert.showAndWait().orElse(exitButton) == newGameButton;
    }

    public boolean showGameOver() {
        alert.setTitle("OJDÅ!");
        alert.setHeaderText("Du klickade på en mina");
        alert.setContentText("Vill du spela igen?");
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
//                button.setStyle("-fx-background-color: #526653;" +
//                        "-fx-border-color: #34483D;" +
//                        "-fx-border-width: 1;" +
//                        "-fx-background-radius: 3;" +
//                        "-fx-border-radius: 3;");
                button.setMinSize(40, 39);
                button.setMaxSize(40, 39);

            }
        }
    }

    private void styleAlert() {
        alert.setGraphic(null);

        // Dialogens bakgrund
        alert.getDialogPane().setStyle(
                "-fx-background-color: pink;" +
                        "-fx-font-family: 'Arial';");

        // Headerns bakgrund
        alert.getDialogPane().lookup(".header-panel").setStyle(
                "-fx-background-color: #ffb6c1;");

        // Rubriktexten
        alert.getDialogPane().lookup(".header-panel .label").setStyle(
                "-fx-text-fill: black;" +
                        "-fx-font-size: 20px;");

        // Innehållstexten
        alert.getDialogPane().lookup(".content").setStyle(
                "-fx-text-fill: black;" +
                        "-fx-font-size: 14px;");

        Button newGameButton = (Button) alert.getDialogPane()
                .lookupButton(this.newGameButton);

        Button exitButton = (Button) alert.getDialogPane()
                .lookupButton(this.exitButton);

        newGameButton.setStyle(
                "-fx-background-color: white;" +
                        "-fx-text-fill: pink;" +
                        "-fx-font-size: 18px;" +
                        "-fx-border-color: black;" +
                        "-fx-border-width: 1;" +
                        "-fx-border-radius: 8;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 8 16 8 16;");

        exitButton.setStyle(
                "-fx-background-color: white;" +
                        "-fx-text-fill: pink;" +
                        "-fx-font-size: 18px;" +
                        "-fx-border-color: black;" +
                        "-fx-border-width: 1;" +
                        "-fx-border-radius: 8;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 8 16 8 16;");
    }
}
