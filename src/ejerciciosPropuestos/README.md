# Ejercicios Propuestos - Clase 5

Estos ejercicios te ayudarán a afianzar tu comprensión de Clases, Objetos y Herencia.

### Ejercicio 1: Jerarquía de Figuras Geométricas

**Objetivo:** Modelar una jerarquía de clases para figuras geométricas.

**Requisitos:**
1.  Crea una superclase `Figura` con un atributo `String color`.
2.  Crea un constructor en `Figura` que reciba e inicialice el color.
3.  Crea una subclase `Circulo` que herede de `Figura`. Debe tener un atributo propio `double radio`. Crea su constructor correspondiente.
4.  Crea una subclase `Rectangulo` que herede de `Figura`. Debe tener atributos propios `double base` y `double altura`. Crea su constructor.
5.  Crea una clase `MainFiguras` con un método `main` para crear un objeto de tipo `Circulo` y otro de tipo `Rectangulo`, y mostrar sus atributos en la consola.

### Ejercicio 2: Jerarquía de Empleados

**Objetivo:** Modelar una jerarquía simple de empleados en una empresa.

**Requisitos:**
1.  Crea una superclase `Empleado` con atributos `String nombre` y `double salario`. Crea su constructor.
2.  Crea un método en `Empleado` llamado `trabajar()` que imprima "El empleado [nombre] está trabajando."
3.  Crea una subclase `Gerente` que herede de `Empleado`. Debe tener un atributo propio `String departamento`. Crea su constructor.
4.  Crea una subclase `Programador` que herede de `Empleado`. Debe tener un atributo propio `String lenguaje`. Crea su constructor.
5.  Crea una clase `MainRecursosHumanos` con un método `main` para crear un objeto `Gerente` y un objeto `Programador`. Muestra sus datos y llama a su método `trabajar()`.