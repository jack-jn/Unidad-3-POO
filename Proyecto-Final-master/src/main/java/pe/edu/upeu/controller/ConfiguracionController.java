package pe.edu.upeu.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import pe.edu.upeu.model.Configuracion;
import pe.edu.upeu.model.Vehiculo;

import pe.edu.upeu.service.ConfiguracionService;
import pe.edu.upeu.service.VehiculoService;

public class ConfiguracionController {

    @FXML
    private TextField txtEmpresa;

    @FXML
    private TextField txtRuc;

    @FXML
    private TextField txtTelefono;

    @FXML
    private TextField txtCorreo;

    @FXML
    private TextArea txtDireccion;

    @FXML
    private TextField txtTarifa5;

    @FXML
    private TextField txtTarifa20;

    @FXML
    private TextField txtTarifa50;

    @FXML
    private TextField txtTarifaMayor;

    // ===== VEHÍCULOS =====

    @FXML
    private ListView<Vehiculo> lvVehiculos;

    @FXML
    private TextField txtNuevoVehiculo;

    private final ConfiguracionService service =
            new ConfiguracionService();

    private final VehiculoService vehiculoService =
            new VehiculoService();

    @FXML
    public void initialize() {

        cargarConfiguracion();
        cargarVehiculos();
    }

    private void cargarConfiguracion() {

        Configuracion c =
                service.obtenerConfiguracion();

        if (c == null) {
            return;
        }

        txtEmpresa.setText(c.getNombreEmpresa());
        txtRuc.setText(c.getRuc());
        txtTelefono.setText(c.getTelefono());
        txtCorreo.setText(c.getCorreo());
        txtDireccion.setText(c.getDireccion());

        txtTarifa5.setText(String.valueOf(c.getTarifa5()));
        txtTarifa20.setText(String.valueOf(c.getTarifa20()));
        txtTarifa50.setText(String.valueOf(c.getTarifa50()));
        txtTarifaMayor.setText(String.valueOf(c.getTarifaMayor()));
    }

    private void cargarVehiculos() {

        lvVehiculos.getItems().clear();

        lvVehiculos.getItems().addAll(
                vehiculoService.listar()
        );
    }

    @FXML
    private void agregarVehiculo() {

        String nombre =
                txtNuevoVehiculo.getText().trim();

        if (nombre.isEmpty()) {

            mostrarError(
                    "Ingrese el nombre del vehículo."
            );

            return;
        }

        boolean ok =
                vehiculoService.guardar(nombre);

        if (ok) {

            txtNuevoVehiculo.clear();

            cargarVehiculos();

            mostrarInfo(
                    "Vehículo agregado correctamente."
            );

        } else {

            mostrarError(
                    "No se pudo agregar el vehículo.\nPuede que ya exista."
            );
        }
    }

    @FXML
    private void eliminarVehiculo() {

        Vehiculo seleccionado =
                lvVehiculos.getSelectionModel()
                        .getSelectedItem();

        if (seleccionado == null) {

            mostrarError(
                    "Seleccione un vehículo."
            );

            return;
        }

        boolean ok =
                vehiculoService.eliminar(
                        seleccionado.getId()
                );

        if (ok) {

            cargarVehiculos();

            mostrarInfo(
                    "Vehículo eliminado correctamente."
            );

        } else {

            mostrarError(
                    "No se pudo eliminar."
            );
        }
    }

    @FXML
    private void guardar() {

        try {

            Configuracion c =
                    new Configuracion();

            c.setId(1);

            c.setNombreEmpresa(txtEmpresa.getText());
            c.setRuc(txtRuc.getText());
            c.setTelefono(txtTelefono.getText());
            c.setCorreo(txtCorreo.getText());
            c.setDireccion(txtDireccion.getText());

            c.setTarifa5(
                    Double.parseDouble(txtTarifa5.getText()));

            c.setTarifa20(
                    Double.parseDouble(txtTarifa20.getText()));

            c.setTarifa50(
                    Double.parseDouble(txtTarifa50.getText()));

            c.setTarifaMayor(
                    Double.parseDouble(txtTarifaMayor.getText()));

            boolean ok =
                    service.actualizarConfiguracion(c);

            if (ok) {

                mostrarInfo(
                        "Configuración guardada correctamente."
                );

            } else {

                mostrarError(
                        "No se pudo guardar la configuración."
                );
            }

        } catch (Exception e) {

            mostrarError(
                    "Verifique los datos ingresados."
            );
        }
    }

    private void mostrarInfo(String mensaje) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Información");

        alert.setHeaderText(null);

        alert.setContentText(mensaje);

        alert.showAndWait();
    }

    private void mostrarError(String mensaje) {

        Alert alert =
                new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");

        alert.setHeaderText(null);

        alert.setContentText(mensaje);

        alert.showAndWait();
    }
}