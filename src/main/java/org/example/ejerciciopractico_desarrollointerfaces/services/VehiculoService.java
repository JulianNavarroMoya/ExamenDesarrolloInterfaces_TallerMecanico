package org.example.ejerciciopractico_desarrollointerfaces.services;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.ejerciciopractico_desarrollointerfaces.dao.VehiculoDAO;
import org.example.ejerciciopractico_desarrollointerfaces.models.Reparacion;
import org.example.ejerciciopractico_desarrollointerfaces.models.Vehiculo;

/**
 * Reglas de negocio del taller: listado, filtros, totales y validaciones.
 */
public class VehiculoService {

    /** Valor del filtro de tipo que muestra todos los vehículos. */
    public static final String TODOS = "Todos";

    /**
     * Devuelve todos los vehículos del taller.
     *
     * @return lista observable con todos los vehículos
     */
    public ObservableList<Vehiculo> findAll() {
        return VehiculoDAO.findAll();
    }

    /**
     * Devuelve los tipos de vehículo que puede elegir el usuario.
     *
     * @return lista con "Todos", "Turismo", "Furgoneta" y "Moto"
     */
    public ObservableList<String> tipos() {
        return FXCollections.observableArrayList(TODOS, "Turismo", "Furgoneta", "Moto");
    }

    /**
     * Busca vehículos por una parte de la matrícula y por tipo.
     *
     * @param matricula parte de la matrícula; si está vacía no filtra
     * @param tipo      tipo de vehículo; "Todos" o vacío no filtra
     * @return lista nueva con los vehículos que coinciden
     */
    public ObservableList<Vehiculo> buscar(String matricula, String tipo) {
        ObservableList<Vehiculo> resultado = FXCollections.observableArrayList();
        String texto = matricula == null ? "" : matricula.trim().toUpperCase();

        for (Vehiculo vehiculo : VehiculoDAO.findAll()) {
            boolean coincideMatricula = vehiculo.getMatricula().toUpperCase().contains(texto);
            boolean coincideTipo = tipo == null || tipo.isEmpty() || tipo.equals(TODOS)
                    || vehiculo.getTipo().equals(tipo);
            if (coincideMatricula && coincideTipo) {
                resultado.add(vehiculo);
            }
        }
        return resultado;
    }

    /**
     * Borra un vehículo del taller junto con su historial de reparaciones.
     *
     * @param vehiculo vehículo que se quiere eliminar
     */
    public void delete(Vehiculo vehiculo) {
        VehiculoDAO.delete(vehiculo);
    }

    /**
     * Cuenta cuántos vehículos hay de un tipo.
     *
     * @param tipo tipo de vehículo (Turismo, Furgoneta o Moto)
     * @return número de vehículos de ese tipo
     */
    public int contarPorTipo(String tipo) {
        int contador = 0;
        for (Vehiculo vehiculo : VehiculoDAO.findAll()) {
            if (vehiculo.getTipo().equals(tipo)) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * Suma los importes de todas las reparaciones del taller.
     *
     * @return total facturado en euros
     */
    public double totalFacturado() {
        double total = 0;
        for (Vehiculo vehiculo : VehiculoDAO.findAll()) {
            for (Reparacion reparacion : vehiculo.getReparaciones()) {
                total += reparacion.getImporte();
            }
        }
        return total;
    }
}
