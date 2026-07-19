package com.actividad.herencia;

/**
 * Clase base que contiene los datos y comportamientos comunes
 * de cualquier persona registrada en el sistema escolar.
 */
public abstract class Persona {
    private final String id;
    private String nombre;
    private String correo;

    public Persona(String id, String nombre, String correo) {
        this.id = validarTexto(id, "El ID");
        this.nombre = validarTexto(nombre, "El nombre");
        this.correo = validarCorreo(correo);
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = validarTexto(nombre, "El nombre");
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = validarCorreo(correo);
    }

    /**
     * Método heredado por las subclases. Devuelve información común.
     * Las clases derivadas lo sobrescriben y reutilizan mediante super.
     */
    public String mostrarInformacion() {
        return "ID: " + id +
                "\nNombre: " + nombre +
                "\nCorreo: " + correo;
    }

    /** Cada subclase define su actividad principal. */
    public abstract String realizarActividad();

    protected static String validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " no puede estar vacío.");
        }
        return valor.trim();
    }

    private static String validarCorreo(String correo) {
        String correoValidado = validarTexto(correo, "El correo");
        if (!correoValidado.contains("@")) {
            throw new IllegalArgumentException("El correo debe contener @.");
        }
        return correoValidado;
    }
}
