package com.actividad.herencia;

/**
 * Clase derivada de Persona con información y métodos propios de un profesor.
 */
public class Profesor extends Persona {
    private final String especialidad;
    private int horasClase;
    private double pagoPorHora;

    public Profesor(String id, String nombre, String correo,
                    String especialidad, int horasClase, double pagoPorHora) {
        super(id, nombre, correo);
        this.especialidad = validarTexto(especialidad, "La especialidad");
        setHorasClase(horasClase);
        setPagoPorHora(pagoPorHora);
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public int getHorasClase() {
        return horasClase;
    }

    public void setHorasClase(int horasClase) {
        if (horasClase < 0) {
            throw new IllegalArgumentException("Las horas de clase no pueden ser negativas.");
        }
        this.horasClase = horasClase;
    }

    public double getPagoPorHora() {
        return pagoPorHora;
    }

    public void setPagoPorHora(double pagoPorHora) {
        if (pagoPorHora < 0) {
            throw new IllegalArgumentException("El pago por hora no puede ser negativo.");
        }
        this.pagoPorHora = pagoPorHora;
    }

    /** Método exclusivo de Profesor. */
    public double calcularPagoSemanal() {
        return horasClase * pagoPorHora;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nTipo: Profesor" +
                "\nEspecialidad: " + especialidad +
                "\nHoras de clase: " + horasClase +
                "\nPago semanal: $" + String.format("%,.2f", calcularPagoSemanal());
    }

    @Override
    public String realizarActividad() {
        return getNombre() + " está impartiendo una clase de " + especialidad + ".";
    }
}
