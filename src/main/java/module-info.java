module com.example.minesweeper {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.minesweeper to javafx.fxml;
    exports com.example.minesweeper;
    exports com.example.minesweeper.model;
    opens com.example.minesweeper.model to javafx.fxml;
    exports com.example.minesweeper.view;
    opens com.example.minesweeper.view to javafx.fxml;
}