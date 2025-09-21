package soluciones2;

// Archivo: Empleado.java
public class Empleado {
    String nombre;
    double salario;
    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }
    public void trabajar() {
        System.out.println("El empleado " + this.nombre + " está trabajando.");
    }
}