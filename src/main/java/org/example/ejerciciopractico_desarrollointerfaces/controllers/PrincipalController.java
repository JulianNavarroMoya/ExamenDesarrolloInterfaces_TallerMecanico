package org.example.ejerciciopractico_desarrollointerfaces.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.ejerciciopractico_desarrollointerfaces.App;
import org.example.ejerciciopractico_desarrollointerfaces.models.Vehiculo;
import org.example.ejerciciopractico_desarrollointerfaces.services.VehiculoService;

import java.io.IOException;
import java.util.Optional;

/**
 * Controlador de la ventana principal: listado, búsqueda y baja de vehículos.
 */
public class PrincipalController {

    @FXML
    private TableView<Vehiculo> tablaVehiculos;
    @FXML
    private TableColumn<Vehiculo, String> colMatricula;
    @FXML
    private TableColumn<Vehiculo, String> colTipo;
    @FXML
    private TableColumn<Vehiculo, String> colPropietario;
    @FXML
    private TextField txtBuscarMatricula;
    @FXML
    private ChoiceBox<String> comboTipo;
    @FXML
    private Button btnBorrar;
    @FXML
    private Button btnAlta;
    @FXML
    private Button btnFicha;
    @FXML
    private Label lblTurismo;
    @FXML
    private Label lblFurgoneta;
    @FXML
    private Label lblMoto;
    @FXML
    private Label lblTotalFacturado;

    private final VehiculoService service = new VehiculoService();

    /**
     * Prepara las columnas, el filtro de tipo, los listeners y el botón de baja.
     */
    @FXML
    public void initialize() {
        colMatricula.setCellValueFactory(celda -> celda.getValue().matriculaProperty());
        colTipo.setCellValueFactory(celda -> celda.getValue().tipoProperty());
        colPropietario.setCellValueFactory(celda -> celda.getValue().propietarioProperty());

        comboTipo.setItems(service.tipos());
        comboTipo.setValue(VehiculoService.TODOS);

        txtBuscarMatricula.textProperty().addListener((observable, viejo, nuevo) -> aplicarFiltro());
        comboTipo.getSelectionModel().selectedItemProperty()
                .addListener((observable, viejo, nuevo) -> aplicarFiltro());

        // El botón solo se puede pulsar si hay un vehículo seleccionado
        btnBorrar.disableProperty().bind(tablaVehiculos.getSelectionModel().selectedItemProperty().isNull());
        btnFicha.disableProperty().bind(tablaVehiculos.getSelectionModel().selectedItemProperty().isNull());

        refrescar();
    }

    /**
     * Vuelve a leer los datos y actualiza el listado y el resumen.
     */
    public void refrescar() {
        aplicarFiltro();
        actualizarResumen();
    }

    /**
     * Vuelve a llenar la tabla con los vehículos que coinciden con la búsqueda.
     */
    private void aplicarFiltro() {
        tablaVehiculos.setItems(service.buscar(txtBuscarMatricula.getText(), comboTipo.getValue()));
    }

    /**
     * Borra el vehículo seleccionado después de pedir confirmación.
     */
    @FXML
    protected void borrarVehiculo() {
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Borrar vehículo");
        alerta.setHeaderText("¿Borrar el vehículo " + seleccionado.getMatricula() + "?");
        alerta.setContentText("También se borrará su historial de reparaciones.");

        Optional<ButtonType> respuesta = alerta.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            service.delete(seleccionado);
            refrescar();
        }
    }

    /**
     * Abre la ventana de alta de vehículo y, al cerrarla, refresca la ventana principal.
     */
    @FXML
    protected void abrirAlta() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("alta-vehiculo.fxml"));
            Scene scene = new Scene(loader.load(), 620, 460);
            scene.getStylesheets().add(App.class.getResource("estilos.css").toExternalForm());

            Stage ventana = new Stage();
            ventana.initOwner(tablaVehiculos.getScene().getWindow());
            ventana.initModality(Modality.WINDOW_MODAL);
            ventana.setTitle("Alta de vehículo");
            ventana.setScene(scene);
            ventana.showAndWait();

            refrescar();
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText("No se ha podido abrir la ventana de alta");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    /**
     * Abre la ficha del vehículo seleccionado y, al cerrarla, refresca la ventana principal.
     */
    @FXML
    protected void abrirFicha() {
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("ficha-vehiculo.fxml"));
            Scene scene = new Scene(loader.load(), 860, 760);
            scene.getStylesheets().add(App.class.getResource("estilos.css").toExternalForm());

            FichaVehiculoController controller = loader.getController();
            controller.setVehiculo(seleccionado);

            Stage ventana = new Stage();
            ventana.initOwner(tablaVehiculos.getScene().getWindow());
            ventana.initModality(Modality.WINDOW_MODAL);
            ventana.setTitle("Ficha de vehículo");
            ventana.setScene(scene);
            ventana.showAndWait();

            refrescar();
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText("No se ha podido abrir la ficha del vehículo");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    /**
     * Recuenta los vehículos de cada tipo y suma lo facturado por el taller.
     */
    private void actualizarResumen() {
        lblTurismo.setText("Turismo: " + service.contarPorTipo("Turismo"));
        lblFurgoneta.setText("Furgoneta: " + service.contarPorTipo("Furgoneta"));
        lblMoto.setText("Moto: " + service.contarPorTipo("Moto"));
        lblTotalFacturado.setText(String.format("Total facturado: %.2f €", service.totalFacturado()));
    }
}
