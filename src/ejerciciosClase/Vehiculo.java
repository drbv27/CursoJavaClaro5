package ejerciciosClase;

/**
 * Esta es la superclase o clase "padre".
 * Define los atributos y comportamientos comunes a todos los vehículos.
 */
public class Vehiculo {
    // Atributos (campos o variables de instancia)
    String marca;
    String modelo;
    int anio;

    /**
     * Constructor para inicializar un objeto Vehiculo.
     */
    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    // Comportamientos (métodos de instancia)
    public void acelerar() {
        System.out.println("El vehículo " + this.marca + " " + this.modelo + " está acelerando...");
    }

    public void frenar() {
        System.out.println("El vehículo está frenando...");
    }
}