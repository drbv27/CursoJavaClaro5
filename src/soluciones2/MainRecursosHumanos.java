package soluciones2;

// Archivo: MainRecursosHumanos.java
public class MainRecursosHumanos {
    public static void main(String[] args) {
        Gerente gerenteDeVentas = new Gerente("Ana", 75000, "Ventas");
        System.out.println("Gerente: " + gerenteDeVentas.nombre + ", Departamento: " + gerenteDeVentas.departamento);
        gerenteDeVentas.trabajar();

        Programador devJava = new Programador("Carlos", 60000, "Java");
        System.out.println("Programador: " + devJava.nombre + ", Lenguaje: " + devJava.lenguaje);
        devJava.trabajar();
    }
}