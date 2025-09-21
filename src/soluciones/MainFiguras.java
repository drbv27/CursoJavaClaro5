package soluciones;

// Archivo: MainFiguras.java
public class MainFiguras {
    public static void main(String[] args) {
        Circulo miCirculo = new Circulo("Rojo", 10.5);
        System.out.println("Círculo de color " + miCirculo.color + " y radio " + miCirculo.radio);

        Rectangulo miRectangulo = new Rectangulo("Azul", 20, 15);
        System.out.println("Rectángulo de color " + miRectangulo.color + ", base " + miRectangulo.base + " y altura " + miRectangulo.altura);
    }
}