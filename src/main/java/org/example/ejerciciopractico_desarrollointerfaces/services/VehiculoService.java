package org.example.ejerciciopractico_desarrollointerfaces.services;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.ejerciciopractico_desarrollointerfaces.dao.VehiculoDAO;
import org.example.ejerciciopractico_desarrollointerfaces.models.Reparacion;
import org.example.ejerciciopractico_desarrollointerfaces.models.Vehiculo;

import java.time.LocalDate;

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
     * @return lista con "Turismo", "Furgoneta" y "Moto"
     */
    public ObservableList<String> tiposVehiculo() {
        return FXCollections.observableArrayList("Turismo", "Furgoneta", "Moto");
    }

    /**
     * Devuelve los tipos para el filtro, empezando por "Todos".
     *
     * @return lista con "Todos" y los tres tipos de vehículo
     */
    public ObservableList<String> tipos() {
        ObservableList<String> lista = tiposVehiculo();
        lista.add(0, TODOS);
        return lista;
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
     * Guarda un vehículo nuevo.
     *
     * @param vehiculo vehículo que se quiere dar de alta
     */
    public void save(Vehiculo vehiculo) {
        VehiculoDAO.save(vehiculo);
    }

    /**
     * Actualiza un vehículo que ya está en la lista.
     *
     * @param vehiculo vehículo con los datos modificados
     */
    public void update(Vehiculo vehiculo) {
        VehiculoDAO.update(vehiculo);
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
     * Cuenta las reparaciones de un vehículo.
     *
     * @param vehiculo vehículo del que se quieren contar las reparaciones
     * @return número de reparaciones del vehículo
     */
    public int contarReparaciones(Vehiculo vehiculo) {
        return vehiculo.getReparaciones().size();
    }

    /**
     * Suma el importe de las reparaciones de un vehículo.
     *
     * @param vehiculo vehículo del que se quieren sumar las reparaciones
     * @return coste total de las reparaciones en euros
     */
    public double costeReparaciones(Vehiculo vehiculo) {
        double total = 0;
        for (Reparacion reparacion : vehiculo.getReparaciones()) {
            total += reparacion.getImporte();
        }
        return total;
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

    /**
     * Comprueba los datos del alta de un vehículo.
     *
     * @param matricula   matrícula escrita (obligatoria)
     * @param tipo        tipo elegido en el desplegable (obligatorio)
     * @param propietario nombre y apellidos (obligatorio)
     * @param telefono    teléfono (opcional, solo números)
     * @return mensaje de error, o cadena vacía si los datos son correctos
     */
    public String validarVehiculo(String matricula, String tipo, String propietario, String telefono) {
        if (matricula == null || matricula.trim().isEmpty()) {
            return "La matrícula es obligatoria.";
        }
        if (tipo == null || tipo.trim().isEmpty()) {
            return "El tipo de vehículo es obligatorio.";
        }
        if (propietario == null || propietario.trim().isEmpty()) {
            return "El propietario es obligatorio.";
        }
        if (!telefono.trim().isEmpty() && !esSoloNumeros(telefono.trim())) {
            return "El teléfono solo puede contener números.";
        }
        return "";
    }

    /**
     * Comprueba los datos de una reparación nueva.
     *
     * @param fecha   fecha de la reparación (obligatoria)
     * @param motivo  motivo en texto breve (obligatorio)
     * @param importe importe escrito por el usuario (obligatorio y positivo)
     * @return mensaje de error, o cadena vacía si los datos son correctos
     */
    public String validarReparacion(LocalDate fecha, String motivo, String importe) {
        if (fecha == null) {
            return "La fecha de la reparación es obligatoria.";
        }
        if (motivo == null || motivo.trim().isEmpty()) {
            return "El motivo de la reparación es obligatorio.";
        }
        if (importe == null || importe.trim().isEmpty()) {
            return "El importe es obligatorio.";
        }
        try {
            double valor = Double.parseDouble(importe.trim().replace(",", "."));
            if (valor <= 0) {
                return "El importe debe ser un número positivo.";
            }
        } catch (NumberFormatException e) {
            return "El importe debe ser un número (por ejemplo 120,50).";
        }
        return "";
    }

    /**
     * Indica si un texto está formado solo por números.
     *
     * @param texto texto que se quiere comprobar
     * @return true si todos sus caracteres son dígitos
     */
    private boolean esSoloNumeros(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
