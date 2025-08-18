Loop - Tabla de Multiplicar en Java con TDD


Este proyecto demuestra el desarrollo de un simple programa en Java que genera una tabla de multiplicar, siguiendo la metodología de Test-Driven Development (TDD) para alcanzar un 80% de cobertura de código.

Enfoque de TDD
El proyecto fue desarrollado siguiendo el ciclo "Rojo, Verde, Refactor" de TDD:

Rojo (Red): Se escribieron tests que fallaron inicialmente porque la funcionalidad no existía. Esto guió el desarrollo.

Verde (Green): Se implementó el código mínimo necesario en Loop.java para que los tests pasaran.

Refactor: Se mejoró el código sin cambiar su comportamiento para mantenerlo limpio y legible.

Pruebas de Cobertura
Para alcanzar el 80% de cobertura, se crearon los siguientes tests en el archivo LoopTests.java:

testMultiplicar(): Valida una multiplicación básica (2 * 3).

testMultiplicarPorCero(): Valida el caso de borde de la multiplicación por cero (5 * 0).

testMultiplicationTableOf5(): Valida el funcionamiento del bucle (for) para generar la tabla de multiplicar del 5.

testMultiplicationTableOfNegativeNumber(): Asegura que el método funciona con números negativos.

testMultiplicationTableOf1(): Cubre la tabla del 1, un caso de borde común.

testMultiplicationTableOfLargeNumber(): Valida que el código maneja números grandes.

test de `toString()` en `Loop.java`.

test en App.java para validar salida por consola.

Requisitos
Java JDK 8 o superior.

Maven.

JUnit 5 como dependencia en el pom.xml.

