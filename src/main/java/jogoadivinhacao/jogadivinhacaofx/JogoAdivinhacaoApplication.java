package jogoadivinhacao.jogadivinhacaofx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class JogoAdivinhacaoApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(JogoAdivinhacaoApplication.class.getResource("jogo-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 260);
        stage.setTitle("Jogo de Adivinhação");
        stage.setScene(scene);
        stage.show();
    }
}
