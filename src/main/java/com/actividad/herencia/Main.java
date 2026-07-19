package com.actividad.herencia;

import java.util.ArrayList;
import java.util.List;

/** Programa principal para crear objetos y comprobar la herencia. */
public class Main {
    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante(
                "E001", "Luis Arzola", "luis.arzola@universidad.mx",
                "Ingeniería de Desarrollo de Software", 3, 92.5);

        Estudiante estudiante2 = new Estudiante(
                "E002", "Ana López", "ana.lopez@universidad.mx",
                "Ingeniería de Desarrollo de Software", 2, 68.0);

        Profesor profesor1 = new Profesor(
                "P001", "Carlos Méndez", "carlos.mendez@universidad.mx",
                "Programación Orientada a Objetos", 20, 350.0);

        // Polimorfismo: una lista de Persona almacena objetos de sus subclases.
        List<Persona> personas = new ArrayList<>();
        personas.add(estudiante1);
        personas.add(estudiante2);
        personas.add(profesor1);

        System.out.println("=== SISTEMA DE GESTIÓN ESCOLAR ===\n");

        for (Persona persona : personas) {
            System.out.println(persona.mostrarInformacion());
            System.out.println(persona.realizarActividad());
            System.out.println("----------------------------------");
        }

        // Pruebas de métodos exclusivos de cada subclase.
        System.out.println("¿Luis aprobó? " + estudiante1.aprobo());
        System.out.printf("Pago semanal del profesor: $%,.2f%n", profesor1.calcularPagoSemanal());
    }
}
