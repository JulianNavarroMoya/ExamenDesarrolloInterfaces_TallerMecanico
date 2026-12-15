package org.example.ejerciciopractico_desarrollointerfaces.dao;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.ejerciciopractico_desarrollointerfaces.models.Reparacion;
import org.example.ejerciciopractico_desarrollointerfaces.models.Vehiculo;

import java.time.LocalDate;

/**
 * Almacenamiento en memoria de los vehículos.
 * No hay base de datos ni ficheros: la lista se llena con datos de ejemplo al arrancar
 * y se pierde al cerrar la aplicación. La lista es estática para que todas las ventanas
 * trabajen sobre los mismos datos.
 */
public class VehiculoDAO {

    private static final ObservableList<Vehiculo> VEHICULOS = FXCollections.observableArrayList();

    static {
        cargarDatosEjemplo();
    }

    /**
     * Devuelve la lista de vehículos que hay en memoria.
     *
     * @return lista observable con todos los vehículos
     */
    public static ObservableList<Vehiculo> findAll() {
        return VEHICULOS;
    }

    /**
     * Añade un vehículo a la lista.
     *
     * @param vehiculo vehículo que se quiere guardar
     */
    public static void save(Vehiculo vehiculo) {
        VEHICULOS.add(vehiculo);
    }

    /**
     * Quita un vehículo de la lista.
     *
     * @param vehiculo vehículo que se quiere borrar
     */
    public static void delete(Vehiculo vehiculo) {
        VEHICULOS.remove(vehiculo);
    }

    /**
     * Actualiza un vehículo de la lista.
     * Como el vehículo es el mismo objeto, no hay que copiar nada: basta con avisar
     * a la lista de que sus datos han cambiado para que la tabla se repinte.
     *
     * @param vehiculo vehículo que se quiere actualizar
     */
    public static void update(Vehiculo vehiculo) {
        int posicion = VEHICULOS.indexOf(vehiculo);
        if (posicion >= 0) {
            VEHICULOS.set(posicion, vehiculo);
        }
    }

    /**
     * Rellena la lista con 7 vehículos de ejemplo de los tres tipos.
     */
    private static void cargarDatosEjemplo() {
        Vehiculo turismo1 = new Vehiculo("1234ABC", "Turismo", LocalDate.of(2018, 6, 20),
                "Javier Ortega", "600555666");
        turismo1.getReparaciones().add(new Reparacion(LocalDate.of(2025, 2, 14), "Cambio de frenos", 180.50));
        turismo1.getReparaciones().add(new Reparacion(LocalDate.of(2025, 3, 2), "Revisión pre-ITV", 65.00));

        Vehiculo turismo2 = new Vehiculo("5678DEF", "Turismo", LocalDate.of(2020, 2, 10),
                "Lucía Márquez", "611222333");
        turismo2.getReparaciones().add(new Reparacion(LocalDate.of(2025, 1, 20), "Sustitución de batería", 95.00));

        Vehiculo turismo3 = new Vehiculo("6789STU", "Turismo", LocalDate.of(2023, 1, 25),
                "Marta Iglesias", "666777888");

        Vehiculo furgoneta1 = new Vehiculo("9012GHI", "Furgoneta", LocalDate.of(2016, 11, 5),
                "Transportes Ruiz S.L.", "622333444");
        furgoneta1.getReparaciones().add(new Reparacion(LocalDate.of(2025, 3, 11), "Cambio de embrague", 620.00));
        furgoneta1.getReparaciones().add(new Reparacion(LocalDate.of(2025, 4, 2), "Revisión general", 150.00));

        Vehiculo furgoneta2 = new Vehiculo("3456JKL", "Furgoneta", LocalDate.of(2021, 9, 30),
                "Andrés Molina", "633444555");

        Vehiculo moto1 = new Vehiculo("7890MNO", "Moto", LocalDate.of(2019, 4, 12),
                "Sara Domínguez", "644555666");
        moto1.getReparaciones().add(new Reparacion(LocalDate.of(2025, 2, 28), "Cambio de neumático trasero", 85.50));

        Vehiculo moto2 = new Vehiculo("2345PQR", "Moto", LocalDate.of(2022, 7, 18),
                "Iván Castro", "655666777");
        moto2.getReparaciones().add(new Reparacion(LocalDate.of(2025, 3, 19), "Ajuste de válvulas", 120.00));

        VEHICULOS.addAll(turismo1, turismo2, turismo3, furgoneta1, furgoneta2, moto1, moto2);
    }
}
