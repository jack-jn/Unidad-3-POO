package pe.edu.upeu.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import pe.edu.upeu.model.Encomienda;
import pe.edu.upeu.repository.EncomiendaRepository;

public class SeguimientoController {

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtPin;

    @FXML
    private Label lblEstado;

    @FXML
    private Label lblRemitente;

    @FXML
    private Label lblDestinatario;

    @FXML
    private Label lblOrigen;

    @FXML
    private Label lblDestino;

    @FXML
    private Label lblVehiculo;

    @FXML
    private Label lblFecha;

    @FXML
    private Label lblCodigo;

    @FXML
    private Label lblPin;

    @FXML
    private void buscar() {

        EncomiendaRepository repository =
                new EncomiendaRepository();

        Encomienda encomienda =
                repository.buscarPorCodigoYPin(
                        txtCodigo.getText(),
                        txtPin.getText()
                );

        if (encomienda == null) {

            lblEstado.setText(
                    "No se encontró la encomienda"
            );

            return;
        }

        String estado =
                encomienda.getEstado().name();

        lblEstado.setText(
                "Estado: " + estado
        );

        lblCodigo.setText(
                "Código: " +
                        encomienda.getCodigo()
        );

        lblPin.setText(
                "PIN: " +
                        txtPin.getText()
        );

        switch (estado) {

            case "PENDIENTE" ->

                    lblEstado.setStyle(
                            "-fx-font-size:20px;" +
                                    "-fx-font-weight:bold;" +
                                    "-fx-text-fill:red;"
                    );

            case "EN_CAMINO" ->

                    lblEstado.setStyle(
                            "-fx-font-size:20px;" +
                                    "-fx-font-weight:bold;" +
                                    "-fx-text-fill:orange;"
                    );

            case "ENTREGADO" ->

                    lblEstado.setStyle(
                            "-fx-font-size:20px;" +
                                    "-fx-font-weight:bold;" +
                                    "-fx-text-fill:green;"
                    );
        }

        lblRemitente.setText(
                "Remitente: "
                        + encomienda.getRemitente()
        );

        lblDestinatario.setText(
                "Destinatario: "
                        + encomienda.getDestinatario()
        );

        lblOrigen.setText(
                "Origen: "
                        + encomienda.getOrigen()
        );

        lblDestino.setText(
                "Destino: "
                        + encomienda.getDestino()
        );

        lblVehiculo.setText(
                "Vehículo: "
                        + encomienda.getVehiculo()
        );

        lblFecha.setText(
                "Fecha: "
                        + encomienda.getFechaEnvio()
        );
    }
}