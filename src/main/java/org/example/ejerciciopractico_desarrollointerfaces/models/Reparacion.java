package org.example.ejerciciopractico_desarrollointerfaces.models;

import java.time.LocalDate;

/**
 * Reparación realizada a un vehículo.
 */
public class Reparacion {

    private final LocalDate fecha;
    private final String motivo;
    private final double importe;

    /**
     * Crea una reparación.
     *
     * @param fecha   fecha de la reparación (obligatoria)
     * @param motivo  motivo en texto breve (obligatorio)
     * @param importe importe en euros, siempre positivo
     */
    public Reparacion(LocalDate fecha, String motivo, double importe) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.importe = importe;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public double getImporte() {
        return importe;
    }
}
