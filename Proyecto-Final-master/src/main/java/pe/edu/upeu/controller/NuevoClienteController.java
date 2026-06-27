package pe.edu.upeu.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pe.edu.upeu.model.Cliente;
import pe.edu.upeu.repository.ClienteRepository;

import java.time.LocalDate;

public class NuevoClienteController {

    @FXML
    private TextField txtCodigo;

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

    @FXML
    private DatePicker dpFecha;

    private ClienteController clienteController;

    public void setClienteController(ClienteController clienteController) {
        this.clienteController = clienteController;
    }

    @FXML
    public void initialize() {

        txtCodigo.setText(
                "CLI-" + System.currentTimeMillis()
        );

        dpFecha.setValue(LocalDate.now());
    }

    @FXML
    private void guardar() {

        if (txtNombre.getText().isBlank()
                || txtDni.getText().isBlank()
                || txtCelular.getText().isBlank()
                || txtCorreo.getText().isBlank()
                || txtDireccion.getText().isBlank()) {

            Alert alert =
                    new Alert(Alert.AlertType.WARNING);

            alert.setTitle("Validación");
            alert.setHeaderText(null);
            alert.setContentText(
                    "Complete todos los campos"
            );

            alert.showAndWait();
            return;
        }

        Cliente cliente = new Cliente();

        cliente.setCodigo(txtCodigo.getText());
        cliente.setNombreCompleto(txtNombre.getText());
        cliente.setDni(txtDni.getText());
        cliente.setTelefono(txtCelular.getText());
        cliente.setCorreo(txtCorreo.getText());
        cliente.setDireccion(txtDireccion.getText());
        cliente.setFechaRegistro(
                dpFecha.getValue().toString()
        );

        ClienteRepository repository =
                new ClienteRepository();

        boolean guardado =
                repository.guardar(cliente);

        if (guardado) {

            if (clienteController != null) {
                clienteController.recargarTabla();
            }

            Alert alert =
                    new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle("Éxito");
            alert.setHeaderText(null);
            alert.setContentText(
                    "Cliente registrado correctamente"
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
                    "No se pudo registrar el cliente"
            );

            alert.showAndWait();
        }
    }

    private void limpiarFormulario() {

        txtNombre.clear();
        txtDni.clear();
        txtCelular.clear();
        txtCorreo.clear();
        txtDireccion.clear();

        txtCodigo.setText(
                "CLI-" + System.currentTimeMillis()
        );

        dpFecha.setValue(LocalDate.now());
    }

    @FXML
    private void cancelar() {

        Stage stage =
                (Stage) txtNombre.getScene().getWindow();

        stage.close();
    }
}