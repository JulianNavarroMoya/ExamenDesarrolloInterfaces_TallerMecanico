package org.example.ejerciciopractico_desarrollointerfaces.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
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
    @FXML
    private DatePicker dpFechaReparacion;
    @FXML
    private TextField txtMotivo;
    @FXML
    private TextField txtImporte;
    @FXML
    private Label lblNumeroReparaciones;
    @FXML
    private Label lblCosteTotal;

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
        actualizarTotales();
    }

    /**
     * Añade al historial la reparación escrita en el formulario.
     */
    @FXML
    protected void nuevaReparacion() {
        String error = service.validarReparacion(dpFechaReparacion.getValue(),
                txtMotivo.getText(), txtImporte.getText());

        if (!error.isEmpty()) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Datos incorrectos");
            alerta.setHeaderText("No se puede registrar la reparación");
            alerta.setContentText(error);
            alerta.showAndWait();
            return;
        }

        double importe = Double.parseDouble(txtImporte.getText().trim().replace(",", "."));
        Reparacion reparacion = new Reparacion(dpFechaReparacion.getValue(),
                txtMotivo.getText().trim(), importe);

        // La tabla ya muestra la lista del vehículo, así que la reparación aparece al momento
        vehiculo.getReparaciones().add(reparacion);

        dpFechaReparacion.setValue(null);
        txtMotivo.clear();
        txtImporte.clear();
        actualizarTotales();
    }

    /**
     * Muestra cuántas reparaciones tiene el vehículo y cuánto suman.
     */
    private void actualizarTotales() {
        lblNumeroReparaciones.setText("Reparaciones: " + service.contarReparaciones(vehiculo));
        lblCosteTotal.setText(String.format("Coste total: %.2f €", service.costeReparaciones(vehiculo)));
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
