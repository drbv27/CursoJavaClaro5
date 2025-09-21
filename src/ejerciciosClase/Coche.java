package ejerciciosClase;

/**
 * La clase Coche es una subclase de Vehiculo.
 * Hereda todos los miembros públicos de Vehiculo y añade los suyos propios.
 */
public class Coche extends Vehiculo {
    // Atributo específico de la clase Coche
    int numeroPuertas;

    /**
     * Constructor de la clase Coche.
     */
    public Coche(String marca, String modelo, int anio, int numeroPuertas) {
        // 'super()' debe ser la PRIMERA línea.
        // Llama al constructor de la superclase (Vehiculo) para inicializar los atributos heredados.
        super(marca, modelo, anio);

        // Ahora inicializamos el atributo propio de Coche.
        this.numeroPuertas = numeroPuertas;
    }

    // Método específico de la clase Coche
    public void tocarBocina() {
        System.out.println("¡Beep beep!");
    }
}