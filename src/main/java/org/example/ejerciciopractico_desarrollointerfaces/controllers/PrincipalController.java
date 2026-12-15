package org.example.ejerciciopractico_desarrollointerfaces.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import org.example.ejerciciopractico_desarrollointerfaces.models.Vehiculo;
import org.example.ejerciciopractico_desarrollointerfaces.services.VehiculoService;

/**
 * Controlador de la ventana principal: listado de vehículos.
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

    private final VehiculoService service = new VehiculoService();

    /**
     * Prepara las columnas de la tabla y carga la lista de vehículos.
     */
    @FXML
    public void initialize() {
        colMatricula.setCellValueFactory(celda -> celda.getValue().matriculaProperty());
        colTipo.setCellValueFactory(celda -> celda.getValue().tipoProperty());
        colPropietario.setCellValueFactory(celda -> celda.getValue().propietarioProperty());

        tablaVehiculos.setItems(service.findAll());
    }
}
