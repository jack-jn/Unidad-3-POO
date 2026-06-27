package pe.edu.upeu.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import pe.edu.upeu.model.Cliente;
import pe.edu.upeu.model.Encomienda;
import pe.edu.upeu.repository.EncomiendaRepository;

import java.util.List;

public class HistorialClienteController {

    @FXML
    private Label lblCliente;

    @FXML
    private TableView<Encomienda> tablaHistorial;

    @FXML
    private TableColumn<Encomienda, String> colCodigo;

    @FXML
    private TableColumn<Encomienda, String> colRemitente;

    @FXML
    private TableColumn<Encomienda, String> colDestinatario;

    @FXML
    private TableColumn<Encomienda, String> colDestino;

    @FXML
    private TableColumn<Encomienda, String> colEstado;

    @FXML
    private TableColumn<Encomienda, String> colFecha;

    @FXML
    public void initialize() {

        colCodigo.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getCodigo()
                )
        );

        colRemitente.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getRemitente()
                )
        );

        colDestinatario.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getDestinatario()
                )
        );

        colDestino.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getDestino()
                )
        );

        colEstado.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getEstado().name()
                )
        );

        colFecha.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getFechaEnvio()
                )
        );
    }

    public void cargarHistorial(Cliente cliente) {

        lblCliente.setText(
                "Cliente: "
                        + cliente.getNombreCompleto()
                        + " | DNI: "
                        + cliente.getDni()
        );

        EncomiendaRepository repository =
                new EncomiendaRepository();

        List<Encomienda> lista =
                repository.historialCliente(
                        cliente.getDni()
                );

        tablaHistorial.setItems(
                FXCollections.observableArrayList(lista)
        );
    }
}