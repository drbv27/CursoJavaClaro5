package soluciones2;

// Archivo: Programador.java
public class Programador extends Empleado {
    String lenguaje;
    public Programador(String nombre, double salario, String lenguaje) {
        super(nombre, salario);
        this.lenguaje = lenguaje;
    }
}