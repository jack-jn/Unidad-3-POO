package pe.edu.upeu.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;
import pe.edu.upeu.model.Encomienda;

public class ValidarPinController {

    @FXML
    private Label lblCodigo;

    @FXML
    private Label lblRemitente;

    @FXML
    private Label lblDestinatario;

    @FXML
    private PasswordField txtPin;

    private Encomienda encomienda;

    private boolean pinCorrecto = false;

    public void setEncomienda(Encomienda encomienda) {

        this.encomienda = encomienda;

        lblCodigo.setText("Código: " + encomienda.getCodigo());

        lblRemitente.setText(
                "Remitente: " + encomienda.getRemitente()
        );

        lblDestinatario.setText(
                "Destinatario: " + encomienda.getDestinatario()
        );
    }

    public boolean isPinCorrecto() {
        return pinCorrecto;
    }

    @FXML
    private void verificar() {

        String pin = txtPin.getText().trim();

        if (pin.isEmpty()) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText(null);
            alert.setTitle("PIN");
            alert.setContentText("Ingrese el PIN de recojo.");
            alert.showAndWait();
            return;
        }

        if (pin.equals(encomienda.getPinRecojo())) {

            pinCorrecto = true;

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText(null);
            alert.setTitle("Entrega");
            alert.setContentText(
                    "PIN correcto.\nEntrega confirmada."
            );
            alert.showAndWait();

            ((Stage) txtPin.getScene().getWindow()).close();

        } else {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setTitle("PIN incorrecto");
            alert.setContentText(
                    "El PIN ingresado no corresponde a esta encomienda."
            );
            alert.showAndWait();

            txtPin.clear();
            txtPin.requestFocus();
        }
    }

    @FXML
    private void cancelar() {

        pinCorrecto = false;

        ((Stage) txtPin.getScene().getWindow()).close();
    }
}