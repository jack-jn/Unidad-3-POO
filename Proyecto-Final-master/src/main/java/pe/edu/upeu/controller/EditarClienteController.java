package pe.edu.upeu.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pe.edu.upeu.model.Cliente;
import pe.edu.upeu.repository.ClienteRepository;

public class EditarClienteController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtDni;

    @FXML
    private TextField txtCelular;

    @FXML
    private TextField txtCorreo;

    @FXML
    private TextField txtDireccion;

    private Cliente cliente;

    private ClienteController clienteController;

    public void setClienteController(
            ClienteController clienteController) {

        this.clienteController = clienteController;
    }

    public void setCliente(Cliente cliente) {

        this.cliente = cliente;

        if (cliente != null) {

            txtNombre.setText(cliente.getNombreCompleto());
            txtDni.setText(cliente.getDni());
            txtCelular.setText(cliente.getTelefono());
            txtCorreo.setText(cliente.getCorreo());
            txtDireccion.setText(cliente.getDireccion());
        }
    }

    @FXML
    public void guardarCambios() {

        if (cliente == null) {
            return;
        }

        cliente.setNombreCompleto(txtNombre.getText());
        cliente.setDni(txtDni.getText());
        cliente.setTelefono(txtCelular.getText());
        cliente.setCorreo(txtCorreo.getText());
        cliente.setDireccion(txtDireccion.getText());

        ClienteRepository repository =
                new ClienteRepository();

        boolean actualizado =
                repository.actualizar(cliente);

        if (actualizado) {

            if (clienteController != null) {
                clienteController.recargarTabla();
            }

            Alert alert =
                    new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle("Éxito");
            alert.setHeaderText(null);
            alert.setContentText(
                    "Cliente actualizado correctamente"
            );

            alert.showAndWait();

            Stage stage =
                    (Stage) txtNombre.getScene().getWindow();

            stage.close();

        } else {

            Alert alert =
                    new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText(
                    "No se pudo actualizar el cliente"
            );

            alert.showAndWait();
        }
    }

    @FXML
    public void initialize() {

    }
}