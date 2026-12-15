package org.example.ejerciciopractico_desarrollointerfaces.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.ejerciciopractico_desarrollointerfaces.models.Vehiculo;
import org.example.ejerciciopractico_desarrollointerfaces.services.VehiculoService;

/**
 * Controlador de la ventana de alta de vehículo.
 */
public class AltaVehiculoController {

    @FXML
    private TextField txtMatricula;
    @FXML
    private ComboBox<String> comboTipoAlta;
    @FXML
    private DatePicker dpFechaMatriculacion;
    @FXML
    private TextField txtPropietario;
    @FXML
    private TextField txtTelefono;

    private final VehiculoService service = new VehiculoService();

    /**
     * Llena el desplegable de tipos de vehículo.
     */
    @FXML
    public void initialize() {
        comboTipoAlta.setItems(service.tiposVehiculo());
    }

    /**
     * Valida los datos y guarda el vehículo. Si algo no es correcto, muestra un aviso.
     */
    @FXML
    protected void guardar() {
        String error = service.validarVehiculo(txtMatricula.getText(), comboTipoAlta.getValue(),
                txtPropietario.getText(), txtTelefono.getText());

        if (!error.isEmpty()) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Datos incorrectos");
            alerta.setHeaderText("No se puede guardar el vehículo");
            alerta.setContentText(error);
            alerta.showAndWait();
            return;
        }

        Vehiculo vehiculo = new Vehiculo(
                txtMatricula.getText().trim().toUpperCase(),
                comboTipoAlta.getValue(),
                dpFechaMatriculacion.getValue(),
                txtPropietario.getText().trim(),
                txtTelefono.getText().trim());

        service.save(vehiculo);
        cerrar();
    }

    /**
     * Cierra la ventana de alta sin guardar.
     */
    @FXML
    protected void cerrar() {
        Stage ventana = (Stage) txtMatricula.getScene().getWindow();
        ventana.close();
    }
}
