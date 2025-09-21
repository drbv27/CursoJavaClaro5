package ejerciciosClase;

public class Concesionario {
    public static void main(String[] args) {
        System.out.println("--- Creando un Coche ---");
        // Creamos un objeto (instancia) de la clase Coche
        Coche miDeportivo = new Coche("Ferrari", "F8", 2023, 2);

        // Accedemos a sus atributos (propios y heredados)
        System.out.println("Vehículo: " + miDeportivo.marca + " " + miDeportivo.modelo);
        System.out.println("Año: " + miDeportivo.anio);
        System.out.println("Puertas: " + miDeportivo.numeroPuertas);

        // Llamamos a sus métodos (propios y heredados)
        miDeportivo.acelerar();
        miDeportivo.tocarBocina();

        System.out.println("\n--- Creando una Motocicleta ---");
        // Creamos un objeto de la clase Motocicleta
        Motocicleta miHarley = new Motocicleta("Harley-Davidson", "Sportster", 2021, false);

        System.out.println("Vehículo: " + miHarley.marca + " " + miHarley.modelo);
        System.out.println("¿Tiene sidecar? " + miHarley.tieneSidecar);

        miHarley.acelerar();
        miHarley.hacerWheelie();
    }
}