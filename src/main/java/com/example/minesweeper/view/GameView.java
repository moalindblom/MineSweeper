package com.example.minesweeper.view;

import com.example.minesweeper.model.Tile;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class GameView {

//    All grafik
//    Ska inte innehålla någon spel-logik
//    Tar emot information från Game om vilken knapp användaren klickade på och uppdaterar knapparnas/spelplanens utseende

    private final Button[][] buttons = new Button[10][10];

    Text text = new Text();
    VBox vBox = new VBox(text, buildBoard());

    private final Image flagIcon = new Image("hazardIcon.png");
    private final Image image = new Image("nukeIcon.png");


    public VBox getBoardView() {
/*      Här ska all grafik kopplade till den yttre layouten vara
        (Just nu skapad som VBox, kan komma att ändras)
        Innehåll:
        - GridPane (spelplan)
        - Text som visar hur många minor som är kvar
        - Eventuell grafisk design
*/

//        text.setText("Minor kvar: " + String.valueOf(); minesPlaced - numberOfMinesLeft
        vBox.setStyle("-fx-background-color: pink;");
        vBox.setSpacing(10);
        vBox.setPadding(new Insets(10));
        return vBox;
    }

    public GridPane buildBoard() {
//      Här ska en grafisk spelplan med knappar skapas med hjälp av GridPane
        GridPane gridPane = new GridPane();
        return gridPane;
    }

    public void updateButtonAppearance(Tile tile) {
/*    Här ska all grafik kopplad till knappens utseende ligga
    - Oöppnad ruta
    - Öppnad ruta
    - Siffra för angränsande minor
    - Ruta med flagga
    - Ruta med mina
 */
    }

    public void updateMineCounter(){
//      - Räknar ner från 10 för varje flagga som placeras
//      - Räknar upp igen när flaggan tas bort
//      - Kopplas till toggle flag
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
