package jogoadivinhacao.jogadivinhacaofx;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Random;

public class JogoAdivinhacaoController {

    //Variavel Numero
    @FXML
    private TextField txtNumero;

    //Variavel numero sorteado
    @FXML
    private Label lblNumeroSorteado;

    //Variavel resultado
    @FXML
    private Label lblResultado;

    @FXML
    private Button btnVerificar;

    @FXML
    private Button btnTentativa;

    @FXML
    protected void initialize() {

    }

    Random r = new Random();

    @FXML
    private void btnVerificar() {
        try {
            //Pega o numero digitado e transforma em Int
            int numero = Integer.parseInt(txtNumero.getText().trim());
            //Cria uma variavel random que armazena numero de 0 a 10
            int random = r.nextInt(0, 10);

            //Mostra o número sorteado
            lblNumeroSorteado.setText(String.valueOf(random));

            //Compara se o numero digitado é igual o Random
            if (numero == random) {
                lblResultado.setText("Acertou!");
            } else {
                lblResultado.setText("Errou! O número era:!" + lblNumeroSorteado);
            }
        } catch (Exception e) {
            lblResultado.setText("Erro: Digite um número válido");
        }
    }
}
