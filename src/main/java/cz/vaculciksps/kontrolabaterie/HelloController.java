package cz.vaculciksps.kontrolabaterie;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField txtNapeti;

    @FXML
    private TextField txtProud;

    @FXML
    private TextField txtNapeti2;

    @FXML
    private TextField txtProud2;

    @FXML
    private Label lblVnitrniOdporBaterie;

    @FXML
    void onBtnVypocti(ActionEvent event) {
        lblVnitrniOdporBaterie.setText("Zatím nic");
    }

}
