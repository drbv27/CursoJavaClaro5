package soluciones2;

// Archivo: Gerente.java
public class Gerente extends Empleado {
    String departamento;
    public Gerente(String nombre, double salario, String departamento) {
        super(nombre, salario);
        this.departamento = departamento;
    }
}