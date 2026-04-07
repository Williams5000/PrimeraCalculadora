package pe.edu.upeu.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    TextField txtNum1, txtNum2;
    @FXML
    Button btnSuma, btnResta;
    @FXML
    Label txtResult;
    @FXML
    public void initialize() {
        btnResta.getStyleClass().setAll("btn","btn-danger");
        btnSuma.setOnAction(actionEvent -> {
            double result=Double.parseDouble(txtNum1.getText())+Double.parseDouble(txtNum2.getText());
            txtResult.setText(String.valueOf(result));
        });
    }

    @FXML
    public void btnResta(ActionEvent e) {
        double result=Double.parseDouble(txtNum1.getText())-Double.parseDouble(txtNum2.getText());
        txtResult.setText(String.valueOf(result));
    }
}
