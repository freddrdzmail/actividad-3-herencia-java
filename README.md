# Actividad formativa 3: Herencia

Proyecto en Java para demostrar herencia, reutilización de código, sobrescritura de métodos y polimorfismo en un sistema básico de gestión escolar.

## Estructura de clases

- `Persona`: clase base abstracta con datos comunes.
- `Estudiante`: clase derivada con carrera, semestre y promedio.
- `Profesor`: clase derivada con especialidad, horas de clase y pago por hora.
- `Main`: crea objetos, invoca métodos heredados y sobrescritos, y muestra los resultados.

## Requisitos

- JDK 17 o superior.
- IntelliJ IDEA, Eclipse, NetBeans o una terminal.

## Ejecución en IntelliJ IDEA

1. Abrir la carpeta del proyecto.
2. Esperar a que IntelliJ reconozca el archivo `pom.xml`.
3. Abrir `Main.java`.
4. Presionar **Run**.

## Ejecución con terminal

```bash
mvn compile
java -cp target/classes com.actividad.herencia.Main
```

## Conceptos aplicados

- Herencia con `extends`.
- Constructor de la clase base mediante `super()`.
- Reutilización de atributos y métodos.
- Encapsulamiento.
- Sobrescritura con `@Override`.
- Métodos exclusivos de cada subclase.
- Polimorfismo mediante una lista de tipo `Persona`.

## Autor

Luis Alfredo Arzola Rodríguez
