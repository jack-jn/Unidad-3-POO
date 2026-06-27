package pe.edu.upeu.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import pe.edu.upeu.service.EncomiendaServiceImp;
import pe.edu.upeu.repository.ClienteRepository;
import pe.edu.upeu.model.Encomienda;
import java.util.HashSet;
import java.util.Set;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;

public class DashboardController {

    @FXML
    private Label lblTotal;

    @FXML
    private Label lblPendientes;

    @FXML
    private Label lblEntregadas;

    @FXML
    private Label lblEnCamino;

    @FXML
    private Label lblCanceladas;

    @FXML
    private Label lblFecha;

    @FXML
    private Label lblHora;

    @FXML
    private Label lblClientes;

    @FXML
    private Label lblIngresos;

    @FXML
    private Label lblDestinos;

    @FXML
    private BarChart<String, Number> barChartEstados;

    @FXML
    private Label lblUltima1;

    @FXML
    private Label lblUltima2;

    @FXML
    private Label lblUltima3;

    @FXML
    private Label lblUltima4;

    @FXML
    private Label lblUltima5;

    @FXML
    public void initialize() {

        EncomiendaServiceImp service =
                new EncomiendaServiceImp();

        ClienteRepository clienteRepository =
                new ClienteRepository();

        lblTotal.setText(
                String.valueOf(
                        service.contarTotal()
                )
        );

        lblPendientes.setText(
                String.valueOf(
                        service.contarPorEstado(
                                "PENDIENTE"
                        )
                )
        );

        lblEnCamino.setText(
                String.valueOf(
                        service.contarPorEstado(
                                "EN_CAMINO"
                        )
                )
        );

        lblEntregadas.setText(
                String.valueOf(
                        service.contarPorEstado(
                                "ENTREGADO"
                        )
                )
        );

        lblCanceladas.setText(
                String.valueOf(
                        service.contarPorEstado(
                                "CANCELADO"
                        )
                )
        );

        lblClientes.setText(
                String.valueOf(
                        clienteRepository.listar().size()
                )
        );

        double ingresos = 0;

        for (Encomienda e : service.listar()) {

            ingresos += e.getPrecio();
        }

        lblIngresos.setText(
                "S/. " + ingresos
        );

        Set<String> destinos = new HashSet<>();

        for (Encomienda e : service.listar()) {

            destinos.add(
                    e.getDestino()
            );
        }

        lblDestinos.setText(
                String.valueOf(
                        destinos.size()
                )
        );

        iniciarReloj();

        cargarGrafico(service);

        cargarUltimasEncomiendas(service);
    }

    private void iniciarReloj() {

        Timeline timeline = new Timeline(
                new KeyFrame(
                        Duration.seconds(1),
                        e -> {

                            lblFecha.setText(
                                    LocalDate.now()
                                            .format(
                                                    DateTimeFormatter.ofPattern(
                                                            "dd/MM/yyyy"
                                                    )
                                            )
                            );

                            lblHora.setText(
                                    LocalTime.now()
                                            .format(
                                                    DateTimeFormatter.ofPattern(
                                                            "HH:mm:ss"
                                                    )
                                            )
                            );
                        }
                )
        );

        timeline.setCycleCount(
                Timeline.INDEFINITE
        );

        timeline.play();
    }

    private void cargarGrafico(
            EncomiendaServiceImp service) {

        XYChart.Series<String, Number> serie =
                new XYChart.Series<>();

        serie.setName("Estados");

        serie.getData().add(
                new XYChart.Data<>(
                        "Pendiente",
                        service.contarPorEstado(
                                "PENDIENTE")
                )
        );

        serie.getData().add(
                new XYChart.Data<>(
                        "En Camino",
                        service.contarPorEstado(
                                "EN_CAMINO")
                )
        );

        serie.getData().add(
                new XYChart.Data<>(
                        "Entregado",
                        service.contarPorEstado(
                                "ENTREGADO")
                )
        );

        serie.getData().add(
                new XYChart.Data<>(
                        "Cancelado",
                        service.contarPorEstado(
                                "CANCELADO")
                )
        );

        barChartEstados.getData().clear();

        barChartEstados.getData().add(
                serie
        );

        barChartEstados.setLegendVisible(false);
    }

    private void cargarUltimasEncomiendas(
            EncomiendaServiceImp service) {

        var lista = service.listar();

        int total = lista.size();

        if (total >= 1) {
            lblUltima1.setText(
                    "📦 " +
                            lista.get(total - 1).getCodigo()
                            + " | " +
                            lista.get(total - 1).getRemitente()
            );
        }

        if (total >= 2) {
            lblUltima2.setText(
                    "📦 " +
                            lista.get(total - 2).getCodigo()
                            + " | " +
                            lista.get(total - 2).getRemitente()
            );
        }

        if (total >= 3) {
            lblUltima3.setText(
                    "📦 " +
                            lista.get(total - 3).getCodigo()
                            + " | " +
                            lista.get(total - 3).getRemitente()
            );
        }

        if (total >= 4) {
            lblUltima4.setText(
                    "📦 " +
                            lista.get(total - 4).getCodigo()
                            + " | " +
                            lista.get(total - 4).getRemitente()
            );
        }

        if (total >= 5) {
            lblUltima5.setText(
                    "📦 " +
                            lista.get(total - 5).getCodigo()
                            + " | " +
                            lista.get(total - 5).getRemitente()
            );
        }
    }
}