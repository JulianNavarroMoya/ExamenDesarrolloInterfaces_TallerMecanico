package org.example.ejerciciopractico_desarrollointerfaces.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import org.example.ejerciciopractico_desarrollointerfaces.models.Reparacion;
import org.example.ejerciciopractico_desarrollointerfaces.models.Vehiculo;
import org.example.ejerciciopractico_desarrollointerfaces.services.VehiculoService;

import java.time.format.DateTimeFormatter;

/**
 * Controlador de la ventana de ficha de un vehículo: datos e historial de reparaciones.
 */
public class FichaVehiculoController {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @FXML
    private Label lblMatricula;
    @FXML
    private Label lblTipo;
    @FXML
    private Label lblFechaMatriculacion;
    @FXML
    private Label lblPropietario;
    @FXML
    private Label lblTelefono;
    @FXML
    private TableView<Reparacion> tablaReparaciones;
    @FXML
    private TableColumn<Reparacion, String> colFecha;
    @FXML
    private TableColumn<Reparacion, String> colMotivo;
    @FXML
    private TableColumn<Reparacion, String> colImporte;

    private final VehiculoService service = new VehiculoService();

    private Vehiculo vehiculo;

    /**
     * Prepara las columnas del historial de reparaciones.
     */
    @FXML
    public void initialize() {
        colFecha.setCellValueFactory(celda ->
                new SimpleStringProperty(celda.getValue().getFecha().format(FORMATO_FECHA)));
        colMotivo.setCellValueFactory(celda ->
                new SimpleStringProperty(celda.getValue().getMotivo()));
        colImporte.setCellValueFactory(celda ->
                new SimpleStringProperty(String.format("%.2f €", celda.getValue().getImporte())));
    }

    /**
     * Muestra en la ficha los datos del vehículo elegido en la ventana principal.
     *
     * @param vehiculo vehículo que se quiere ver
     */
    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;

        lblMatricula.setText(vehiculo.getMatricula());
        lblTipo.setText(vehiculo.getTipo());
        lblFechaMatriculacion.setText(vehiculo.getFechaMatriculacion() == null
                ? "-" : vehiculo.getFechaMatriculacion().format(FORMATO_FECHA));
        lblPropietario.setText(vehiculo.getPropietario());
        lblTelefono.setText(vehiculo.getTelefono().isEmpty() ? "-" : vehiculo.getTelefono());

        tablaReparaciones.setItems(vehiculo.getReparaciones());
    }

    /**
     * Cierra la ficha guardando los cambios del vehículo.
     */
    @FXML
    protected void guardar() {
        service.update(vehiculo);
        cerrar();
    }

    /**
     * Cierra la ventana de la ficha.
     */
    @FXML
    protected void cerrar() {
        Stage ventana = (Stage) lblMatricula.getScene().getWindow();
        ventana.close();
    }
}
