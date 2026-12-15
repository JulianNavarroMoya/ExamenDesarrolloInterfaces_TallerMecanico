package org.example.ejerciciopractico_desarrollointerfaces.models;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

/**
 * Vehículo atendido en el taller.
 * La matrícula, el tipo y el propietario son propiedades para poder mostrarlos en la tabla.
 */
public class Vehiculo {

    private final SimpleStringProperty matricula;
    private final SimpleStringProperty tipo;
    private final SimpleStringProperty propietario;
    private final String telefono;
    private final LocalDate fechaMatriculacion;
    private final ObservableList<Reparacion> reparaciones = FXCollections.observableArrayList();

    /**
     * Crea un vehículo con todos sus datos.
     *
     * @param matricula          matrícula del vehículo (obligatoria)
     * @param tipo               Turismo, Furgoneta o Moto (obligatorio)
     * @param fechaMatriculacion fecha de matriculación (puede ser null)
     * @param propietario        nombre y apellidos del propietario (obligatorio)
     * @param telefono           teléfono de contacto (puede ser vacío)
     */
    public Vehiculo(String matricula, String tipo, LocalDate fechaMatriculacion,
                    String propietario, String telefono) {
        this.matricula = new SimpleStringProperty(matricula);
        this.tipo = new SimpleStringProperty(tipo);
        this.propietario = new SimpleStringProperty(propietario);
        this.fechaMatriculacion = fechaMatriculacion;
        this.telefono = telefono;
    }

    public String getMatricula() {
        return matricula.get();
    }

    public void setMatricula(String matricula) {
        this.matricula.set(matricula);
    }

    public SimpleStringProperty matriculaProperty() {
        return matricula;
    }

    public String getTipo() {
        return tipo.get();
    }

    public void setTipo(String tipo) {
        this.tipo.set(tipo);
    }

    public SimpleStringProperty tipoProperty() {
        return tipo;
    }

    public String getPropietario() {
        return propietario.get();
    }

    public void setPropietario(String propietario) {
        this.propietario.set(propietario);
    }

    public SimpleStringProperty propietarioProperty() {
        return propietario;
    }

    public String getTelefono() {
        return telefono;
    }

    public LocalDate getFechaMatriculacion() {
        return fechaMatriculacion;
    }

    /**
     * Devuelve el historial de reparaciones del vehículo.
     *
     * @return lista observable de reparaciones (puede estar vacía)
     */
    public ObservableList<Reparacion> getReparaciones() {
        return reparaciones;
    }
}
