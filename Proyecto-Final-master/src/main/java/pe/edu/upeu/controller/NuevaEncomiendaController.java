package pe.edu.upeu.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import pe.edu.upeu.enums.EstadoEncomienda;
import pe.edu.upeu.model.Encomienda;
import pe.edu.upeu.service.EncomiendaServiceImp;
import pe.edu.upeu.utils.AlertUtil;
import pe.edu.upeu.utils.GeneradorCodigo;
import pe.edu.upeu.utils.GeneradorPin;
import pe.edu.upeu.model.Configuracion;
import pe.edu.upeu.service.ConfiguracionService;
import pe.edu.upeu.model.Vehiculo;
import pe.edu.upeu.service.VehiculoService;

public class NuevaEncomiendaController {

    private EncomiendaController encomiendaController;

    private final EncomiendaServiceImp service =
            new EncomiendaServiceImp();

    private final VehiculoService vehiculoService =
            new VehiculoService();

    private final ConfiguracionService configuracionService =
            new ConfiguracionService();

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtRemitente;

    @FXML
    private TextField txtDestinatario;

    @FXML
    private TextField txtDniRemitente;

    @FXML
    private TextField txtDniDestinatario;

    @FXML
    private ComboBox<String> cbVehiculo;

    @FXML
    private TextField txtPlaca;

    @FXML
    private TextField txtOrigen;

    @FXML
    private TextField txtDestino;

    @FXML
    private TextArea txtDescripcion;

    @FXML
    private TextField txtPeso;

    @FXML
    private TextField txtPrecio;

    @FXML
    private TextField txtFecha;

    @FXML
    private ComboBox<EstadoEncomienda> cbEstado;

    @FXML
    private TextField txtPin;

    @FXML
    public void initialize() {

        for (Vehiculo v : vehiculoService.listar()) {

            cbVehiculo.getItems().add(
                    v.getNombre()
            );
        }

        cbEstado.getItems().addAll(
                EstadoEncomienda.values()
        );

        txtCodigo.setText(
                GeneradorCodigo.generarCodigo()
        );

        txtCodigo.setEditable(false);

        txtPrecio.setEditable(false);

        txtFecha.setText(
                java.time.LocalDate.now().toString()
        );

        txtPin.setText("Se genera al guardar");



    }

    @FXML
    private void calcularPrecio() {

        try {

            double peso = Double.parseDouble(txtPeso.getText());

            Configuracion config =
                    configuracionService.obtenerConfiguracion();

            if (config == null) {

                AlertUtil.mostrarError(
                        "Configuración",
                        "No existe configuración del sistema."
                );

                return;
            }

            double precio;

            if (peso <= 5) {

                precio = config.getTarifa5();

            } else if (peso <= 20) {

                precio = config.getTarifa20();

            } else if (peso <= 50) {

                precio = config.getTarifa50();

            } else {

                precio = config.getTarifaMayor();
            }

            txtPrecio.setText(String.valueOf(precio));

        } catch (NumberFormatException e) {

            txtPrecio.clear();
        }
    }

    public void setEncomiendaController(
            EncomiendaController controller) {

        this.encomiendaController = controller;
    }

    @FXML
    private void guardar() {

        if (txtRemitente.getText().isBlank()
                || txtDniRemitente.getText().isBlank()
                || txtDestinatario.getText().isBlank()
                || txtDniDestinatario.getText().isBlank()
                || txtOrigen.getText().isBlank()
                || txtDestino.getText().isBlank()
                || txtPeso.getText().isBlank()
                || txtPlaca.getText().isBlank()
                || cbVehiculo.getValue() == null
                || cbEstado.getValue() == null) {

            AlertUtil.mostrarError(
                    "Validación",
                    "Complete todos los campos obligatorios"
            );

            return;
        }

        try {

            Encomienda encomienda = new Encomienda();

            encomienda.setCodigo(
                    txtCodigo.getText()
            );

            encomienda.setRemitente(
                    txtRemitente.getText()
            );

            encomienda.setDniRemitente(
                    txtDniRemitente.getText()
            );

            encomienda.setDestinatario(
                    txtDestinatario.getText()
            );

            encomienda.setDniDestinatario(
                    txtDniDestinatario.getText()
            );

            encomienda.setOrigen(
                    txtOrigen.getText()
            );

            encomienda.setDestino(
                    txtDestino.getText()
            );

            encomienda.setDescripcion(
                    txtDescripcion.getText()
            );

            double peso =
                    Double.parseDouble(
                            txtPeso.getText()
                    );

            double precio =
                    Double.parseDouble(
                            txtPrecio.getText()
                    );

            if (peso <= 0 || precio <= 0) {

                AlertUtil.mostrarError(
                        "Validación",
                        "Peso y precio deben ser mayores que cero"
                );

                return;
            }

            encomienda.setPeso(peso);

            encomienda.setPrecio(precio);

            encomienda.setEstado(
                    cbEstado.getValue()
            );

            encomienda.setFechaEnvio(
                    java.time.LocalDate.now().toString()
            );

            encomienda.setVehiculo(
                    cbVehiculo.getValue()
            );

            encomienda.setPlacaVehiculo(
                    txtPlaca.getText()
            );

            String pin =
                    GeneradorPin.generarPin();

            encomienda.setPinRecojo(pin);

            txtPin.setText(pin);

            boolean resultado =
                    service.guardar(encomienda);

            if (resultado) {

                AlertUtil.mostrarInfo(
                        "Encomienda Registrada",
                        "La encomienda fue registrada correctamente.\n\n"
                                + "PIN DE RECOJO: " + pin
                );

                if (encomiendaController != null) {
                    encomiendaController.cargarDatos();
                }

                // Cerrar automáticamente la ventana
                javafx.stage.Stage stage =
                        (javafx.stage.Stage)
                                txtCodigo.getScene().getWindow();

                stage.close();

            } else {

                AlertUtil.mostrarError(
                        "Error",
                        "No se pudo registrar"
                );
            }

        } catch (NumberFormatException e) {

            AlertUtil.mostrarError(
                    "Error",
                    "Peso y precio deben ser numéricos"
            );

        } catch (Exception e) {

            AlertUtil.mostrarError(
                    "Error",
                    "Verifique los datos ingresados"
            );

            e.printStackTrace();
        }
    }

    @FXML
    private void cancelar() {

        txtRemitente.clear();
        txtDniRemitente.clear();

        txtDestinatario.clear();
        txtDniDestinatario.clear();

        txtOrigen.clear();
        txtDestino.clear();

        txtDescripcion.clear();

        txtPeso.clear();
        txtPrecio.clear();

        txtPlaca.clear();

        cbVehiculo.getSelectionModel().clearSelection();
        cbEstado.getSelectionModel().clearSelection();

    }

}