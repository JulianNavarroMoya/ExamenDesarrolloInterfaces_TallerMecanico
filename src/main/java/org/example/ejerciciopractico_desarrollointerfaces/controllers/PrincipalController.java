package org.example.ejerciciopractico_desarrollointerfaces.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.ejerciciopractico_desarrollointerfaces.models.Vehiculo;
import org.example.ejerciciopractico_desarrollointerfaces.services.VehiculoService;

/**
 * Controlador de la ventana principal: listado y búsqueda de vehículos.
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

    private final VehiculoService service = new VehiculoService();

    /**
     * Prepara las columnas, el filtro de tipo y los listeners de la búsqueda.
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

        aplicarFiltro();
    }

    /**
     * Vuelve a llenar la tabla con los vehículos que coinciden con la búsqueda.
     */
    private void aplicarFiltro() {
        tablaVehiculos.setItems(service.buscar(txtBuscarMatricula.getText(), comboTipo.getValue()));
    }
}
