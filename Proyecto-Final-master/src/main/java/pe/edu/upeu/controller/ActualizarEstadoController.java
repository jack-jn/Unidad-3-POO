package pe.edu.upeu.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

import pe.edu.upeu.enums.EstadoEncomienda;
import pe.edu.upeu.model.Encomienda;
import pe.edu.upeu.service.EncomiendaServiceImp;
import pe.edu.upeu.utils.AlertUtil;
import javafx.scene.control.Label;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ActualizarEstadoController {

    @FXML
    private ComboBox<EstadoEncomienda> cbEstado;
    @FXML
    private Label lblCodigo;

    @FXML
    private Label lblEstadoActual;


    private Encomienda encomienda;
    private EncomiendaController encomiendaController;

    private final EncomiendaServiceImp service =
            new EncomiendaServiceImp();

    @FXML
    public void initialize() {

        cbEstado.getItems().addAll(
                EstadoEncomienda.values()
        );
    }

    public void cargarEncomienda(
            Encomienda encomienda)
    {
        lblCodigo.setText(
                "Código: " +
                        encomienda.getCodigo()
        );

        lblEstadoActual.setText(
                "Estado actual: " +
                        encomienda.getEstado().name()
        );

        this.encomienda = encomienda;

        cbEstado.setValue(
                encomienda.getEstado()
        );
    }
    public void setEncomiendaController(
            EncomiendaController controller) {

        this.encomiendaController = controller;
    }

    @FXML
    private void actualizar() {

        EstadoEncomienda nuevoEstado = cbEstado.getValue();

        // Si se quiere marcar como ENTREGADO
        if (nuevoEstado == EstadoEncomienda.ENTREGADO) {

            try {

                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/view/validar_pin.fxml")
                );

                Scene scene = new Scene(loader.load());

                ValidarPinController controller =
                        loader.getController();

                controller.setEncomienda(encomienda);

                Stage stage = new Stage();
                stage.setTitle("Confirmación de Entrega");
                stage.setScene(scene);

                // Espera hasta cerrar la ventana
                stage.showAndWait();

                // Si el PIN no fue correcto
                if (!controller.isPinCorrecto()) {
                    return;
                }

            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }

        boolean confirmar =
                AlertUtil.confirmar(
                        "Actualizar Estado",
                        "¿Desea cambiar el estado de la encomienda?"
                );

        if (!confirmar) {
            return;
        }

        boolean actualizado =
                service.actualizarEstado(
                        encomienda.getId(),
                        nuevoEstado.name()
                );

        if (actualizado) {

            AlertUtil.mostrarInfo(
                    "Éxito",
                    "Estado actualizado correctamente."
            );

            if (encomiendaController != null) {
                encomiendaController.cargarDatos();
            }

            cbEstado.getScene()
                    .getWindow()
                    .hide();

        } else {

            AlertUtil.mostrarError(
                    "Error",
                    "No se pudo actualizar el estado."
            );
        }
    }
    @FXML
    private void cancelar() {

        cbEstado.getScene()
                .getWindow()
                .hide();
    }
}
