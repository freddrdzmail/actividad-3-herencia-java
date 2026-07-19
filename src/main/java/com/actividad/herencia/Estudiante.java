package com.actividad.herencia;

/**
 * Clase derivada de Persona. Reutiliza id, nombre, correo y sus métodos,
 * y agrega atributos y comportamientos propios de un estudiante.
 */
public class Estudiante extends Persona {
    private final String carrera;
    private int semestre;
    private double promedio;

    public Estudiante(String id, String nombre, String correo,
                      String carrera, int semestre, double promedio) {
        // super llama al constructor de la clase base Persona.
        super(id, nombre, correo);
        this.carrera = validarTexto(carrera, "La carrera");
        setSemestre(semestre);
        setPromedio(promedio);
    }

    public String getCarrera() {
        return carrera;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        if (semestre < 1 || semestre > 12) {
            throw new IllegalArgumentException("El semestre debe estar entre 1 y 12.");
        }
        this.semestre = semestre;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        if (promedio < 0 || promedio > 100) {
            throw new IllegalArgumentException("El promedio debe estar entre 0 y 100.");
        }
        this.promedio = promedio;
    }

    /** Método exclusivo de Estudiante. */
    public boolean aprobo() {
        return promedio >= 70;
    }

    /** Sobrescritura: amplía el método heredado de Persona. */
    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nTipo: Estudiante" +
                "\nCarrera: " + carrera +
                "\nSemestre: " + semestre +
                "\nPromedio: " + String.format("%.1f", promedio) +
                "\nEstatus: " + (aprobo() ? "Aprobado" : "No aprobado");
    }

    @Override
    public String realizarActividad() {
        return getNombre() + " está estudiando y realizando actividades de " + carrera + ".";
    }
}
