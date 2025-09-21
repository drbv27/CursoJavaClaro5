package ejerciciosClase;

/**
 * La clase Motocicleta es otra subclase de Vehiculo.
 */
public class Motocicleta extends Vehiculo {
    // Atributo específico
    boolean tieneSidecar;

    /**
     * Constructor de la clase Motocicleta.
     */
    public Motocicleta(String marca, String modelo, int anio, boolean tieneSidecar) {
        // Llama al constructor de la clase padre (Vehiculo)
        super(marca, modelo, anio);

        // Inicializa su propio atributo
        this.tieneSidecar = tieneSidecar;
    }

    // Método específico
    public void hacerWheelie() {
        System.out.println("La motocicleta " + this.marca + " está haciendo un wheelie!");
    }
}