package fer.dev;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class LoopTests {

@Test
public void testMultiplicar() {
    Loop tabla = new Loop();
    assertEquals(6, tabla.multiplicar(2, 3));
}
@Test
public void testMultiplicarPorCero() {
    Loop tabla = new Loop();
    assertEquals(0, tabla.multiplicar(5, 0));
}
@Test
public void testMultiplicationTableOf5() {
    Loop table = new Loop();
    int[] expected = {5, 10, 15, 20, 25, 30, 35, 40, 45, 50};
    assertArrayEquals(expected, table.getMultiplicationTable(5));
}
@Test
public void testMultiplicationTableOfNegativeNumber() {
    Loop table = new Loop();
    int[] expected = {-2, -4, -6, -8, -10, -12, -14, -16, -18, -20};
    assertArrayEquals(expected, table.getMultiplicationTable(-2));
}
@Test
public void testMultiplicationTableOfLargeNumber() {
    Loop table = new Loop();
    int[] expected = {1000, 2000, 3000, 4000, 5000, 6000, 7000, 8000, 9000, 10000};
    assertArrayEquals(expected, table.getMultiplicationTable(1000));
}
@Test
public void testToStringNotNull() {
    Loop table = new Loop();
    assertNotNull(table.toString());
    assertTrue(table.toString().contains("Multiplico")); 
}
@Test
    public void testMainPrintsTableOf5() {
        // Redirigir System.out a un stream temporal
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        // Ejecutar el main
        App.main(new String[]{});

        // Restaurar System.out
        System.setOut(System.out);

        // Convertir salida a String
        String output = outContent.toString();

        // Verificar que contenga lo esperado
        assertTrue(output.contains("Tabla del 5"));
        assertTrue(output.contains("5"));
        assertTrue(output.contains("50"));
    }
}

