package pe.edu.upeu.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import pe.edu.upeu.service.EncomiendaServiceImp;
import pe.edu.upeu.repository.ClienteRepository;
import pe.edu.upeu.model.Encomienda;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;

public class ReportesController {

    @FXML
    private Label lblTotal;

    @FXML
    private Label lblPendientes;

    @FXML
    private Label lblEnCamino;

    @FXML
    private Label lblEntregadas;

    @FXML
    private Label lblCanceladas;

    @FXML
    private Label lblClientes;

    @FXML
    private Label lblIngresos;

    @FXML
    private BarChart<String, Number> barChartEstados;

    private final EncomiendaServiceImp service =
            new EncomiendaServiceImp();

    @FXML
    public void initialize() {

        ClienteRepository clienteRepository =
                new ClienteRepository();

        lblClientes.setText(
                String.valueOf(
                        clienteRepository.listar().size()
                )
        );

        lblTotal.setText(
                String.valueOf(
                        service.listar().size()
                )
        );

        lblPendientes.setText(
                String.valueOf(
                        service.contarPorEstado("PENDIENTE")
                )
        );

        lblEnCamino.setText(
                String.valueOf(
                        service.contarPorEstado("EN_CAMINO")
                )
        );

        lblEntregadas.setText(
                String.valueOf(
                        service.contarPorEstado("ENTREGADO")
                )
        );

        lblCanceladas.setText(
                String.valueOf(
                        service.contarPorEstado("CANCELADO")
                )
        );

        double ingresos = 0;

        for (Encomienda e : service.listar()) {

            ingresos += e.getPrecio();
        }

        lblIngresos.setText(
                "S/. " + ingresos
        );

        XYChart.Series<String, Number> serie =
                new XYChart.Series<>();

        serie.setName("Estados");

        serie.getData().add(
                new XYChart.Data<>(
                        "Pendiente",
                        service.contarPorEstado("PENDIENTE")
                )
        );

        serie.getData().add(
                new XYChart.Data<>(
                        "En Camino",
                        service.contarPorEstado("EN_CAMINO")
                )
        );

        serie.getData().add(
                new XYChart.Data<>(
                        "Entregado",
                        service.contarPorEstado("ENTREGADO")
                )
        );

        barChartEstados.getData().add(serie);

        barChartEstados.setLegendVisible(false);

        barChartEstados.setTitle(
                "Estado Actual de las Encomiendas"
        );
    }
}
