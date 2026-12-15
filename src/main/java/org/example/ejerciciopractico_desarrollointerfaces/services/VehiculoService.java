package org.example.ejerciciopractico_desarrollointerfaces.services;

import javafx.collections.ObservableList;
import org.example.ejerciciopractico_desarrollointerfaces.dao.VehiculoDAO;
import org.example.ejerciciopractico_desarrollointerfaces.models.Vehiculo;

/**
 * Reglas de negocio del taller: listado, filtros, totales y validaciones.
 */
public class VehiculoService {

    /**
     * Devuelve todos los vehículos del taller.
     *
     * @return lista observable con todos los vehículos
     */
    public ObservableList<Vehiculo> findAll() {
        return VehiculoDAO.findAll();
    }
}
