module jogoadivinhacao.jogadivinhacaofx {
    requires javafx.controls;
    requires javafx.fxml;


    opens jogoadivinhacao.jogadivinhacaofx to javafx.fxml;
    exports jogoadivinhacao.jogadivinhacaofx;
}