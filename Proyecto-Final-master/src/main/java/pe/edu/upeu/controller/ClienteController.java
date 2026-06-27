package pe.edu.upeu.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;
import javafx.scene.control.TextField;

import pe.edu.upeu.model.Cliente;
import pe.edu.upeu.repository.ClienteRepository;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.collections.ObservableList;

import java.util.List;

public class ClienteController {

    @FXML
    private TableView<Cliente> tablaClientes;

    @FXML
    private TextField txtBuscar;

    private ObservableList<Cliente> clientes;

    @FXML
    private TableColumn<Cliente, String> colCodigo;

    @FXML
    private TableColumn<Cliente, String> colNombre;

    @FXML
    private TableColumn<Cliente, String> colDni;

    @FXML
    private TableColumn<Cliente, String> colCelular;

    @FXML
    private TableColumn<Cliente, String> colCorreo;

    @FXML
    private TableColumn<Cliente, String> colFecha;


    @FXML
    public void initialize() {

        colCodigo.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getCodigo()));

        colNombre.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getNombreCompleto()));

        colDni.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getDni()));

        colCelular.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getTelefono()));

        colCorreo.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getCorreo()));

        colFecha.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getFechaRegistro()));

        cargarClientes();

        activarBusqueda();

        txtBuscar.textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    ClienteRepository repository =
                            new ClienteRepository();

                    tablaClientes.setItems(
                            FXCollections.observableArrayList(
                                    repository.buscar(newValue)
                            )
                    );
                }
        );
    }

    public void cargarClientes() {

        ClienteRepository repository =
                new ClienteRepository();

        List<Cliente> lista =
                repository.listar();

        clientes =
                FXCollections.observableArrayList(lista);

        tablaClientes.setItems(clientes);
    }

    public void recargarTabla() {

        cargarClientes();

        activarBusqueda();
    }

    @FXML
    private void nuevoCliente() {

        try {

            FXMLLoader loader =
                    new FXMLLoader(
                            getClass().getResource(
                                    "/view/nuevo_cliente.fxml"
                            )
                    );

            AnchorPane pane = loader.load();

            NuevoClienteController controller =
                    loader.getController();

            controller.setClienteController(this);

            Stage stage = new Stage();

            stage.setTitle("Nuevo Cliente");
            stage.setScene(new Scene(pane));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void editarCliente() {

        Cliente cliente =
                tablaClientes.getSelectionModel()
                        .getSelectedItem();

        if (cliente == null) {
            System.out.println("Seleccione un cliente");
            return;
        }

        try {

            FXMLLoader loader =
                    new FXMLLoader(
                            getClass().getResource(
                                    "/view/editar_cliente.fxml"
                            )
                    );

            AnchorPane pane = loader.load();

            EditarClienteController controller =
                    loader.getController();

            controller.setCliente(cliente);
            controller.setClienteController(this);

            Stage stage = new Stage();
            stage.setTitle("Editar Cliente");
            stage.setScene(new Scene(pane));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void eliminarCliente() {

        Cliente cliente =
                tablaClientes.getSelectionModel()
                        .getSelectedItem();

        if (cliente == null) {

            Alert alert =
                    new Alert(Alert.AlertType.WARNING);

            alert.setTitle("Aviso");
            alert.setHeaderText(null);
            alert.setContentText(
                    "Seleccione un cliente para eliminar"
            );

            alert.showAndWait();
            return;
        }

        Alert confirmacion =
                new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);

        confirmacion.setContentText(
                "¿Desea eliminar al cliente:\n\n"
                        + cliente.getNombreCompleto()
                        + " ?"
        );

        Optional<ButtonType> resultado =
                confirmacion.showAndWait();

        if (resultado.isPresent()
                && resultado.get() == ButtonType.OK) {

            ClienteRepository repository =
                    new ClienteRepository();

            boolean eliminado =
                    repository.eliminar(cliente.getId());

            if (eliminado) {

                cargarClientes();

                Alert alert =
                        new Alert(Alert.AlertType.INFORMATION);

                alert.setTitle("Éxito");
                alert.setHeaderText(null);
                alert.setContentText(
                        "Cliente eliminado correctamente"
                );

                alert.showAndWait();

            } else {

                Alert alert =
                        new Alert(Alert.AlertType.ERROR);

                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText(
                        "No se pudo eliminar el cliente"
                );

                alert.showAndWait();
            }
        }
    }

    @FXML
    private void verHistorial() {

        Cliente cliente =
                tablaClientes.getSelectionModel()
                        .getSelectedItem();

        if (cliente == null) {

            Alert alert =
                    new Alert(Alert.AlertType.WARNING);

            alert.setTitle("Aviso");
            alert.setHeaderText(null);
            alert.setContentText(
                    "Seleccione un cliente"
            );

            alert.showAndWait();
            return;
        }

        try {

            FXMLLoader loader =
                    new FXMLLoader(
                            getClass().getResource(
                                    "/view/historial_cliente.fxml"
                            )
                    );

            AnchorPane pane = loader.load();

            HistorialClienteController controller =
                    loader.getController();

            controller.cargarHistorial(cliente);

            Stage stage = new Stage();

            stage.setTitle(
                    "Historial - "
                            + cliente.getNombreCompleto()
            );

            stage.setScene(new Scene(pane));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void activarBusqueda() {

        FilteredList<Cliente> filtro =
                new FilteredList<>(clientes, b -> true);

        txtBuscar.textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    filtro.setPredicate(cliente -> {

                        if (newValue == null ||
                                newValue.isEmpty()) {

                            return true;
                        }

                        String texto =
                                newValue.toLowerCase();

                        return cliente
                                .getNombreCompleto()
                                .toLowerCase()
                                .contains(texto)

                                ||

                                cliente
                                        .getDni()
                                        .toLowerCase()
                                        .contains(texto);
                    });
                });

        SortedList<Cliente> sorted =
                new SortedList<>(filtro);

        sorted.comparatorProperty().bind(
                tablaClientes.comparatorProperty()
        );

        tablaClientes.setItems(sorted);
    }
}