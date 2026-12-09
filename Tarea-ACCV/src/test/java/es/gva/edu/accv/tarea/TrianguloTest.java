package es.gva.edu.accv.tarea;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas funcionales de la clase Triangulo.
 * @author Angie Carolina Correa Vélez
 */
public class TrianguloTest {

    @Test
    public void testGetLados() {
        Triangulo t = new Triangulo(3, 4, 5);

        assertEquals(3.0, t.getLado1(), 0.001);
        assertEquals(4.0, t.getLado2(), 0.001);
        assertEquals(5.0, t.getLado3(), 0.001);
    }

    @Test
    public void testSetLados() {
        Triangulo t = new Triangulo(3, 4, 5);

        t.setLado1(6);
        t.setLado2(8);
        t.setLado3(10);

        assertEquals(6.0, t.getLado1(), 0.001);
        assertEquals(8.0, t.getLado2(), 0.001);
        assertEquals(10.0, t.getLado3(), 0.001);
    }

    @Test
    public void testToString() {
        Triangulo t = new Triangulo(3, 4, 5);

        assertEquals(
            "Triangulo{lado1=3.0, lado2=4.0, lado3=5.0}",
            t.toString()
        );
    }

    @Test
    public void testCalcularArea() {
        Triangulo t1 = new Triangulo(3, 4, 5);
        Triangulo t2 = new Triangulo(6, 8, 10);
        Triangulo t3 = new Triangulo(0, 0, 0);

        assertEquals(6.0, t1.calcularArea(), 0.001);
        assertEquals(24.0, t2.calcularArea(), 0.001);
        assertEquals(0.0, t3.calcularArea(), 0.001);
    }

    @Test
    public void testCalcularPerimetro() {
        Triangulo t1 = new Triangulo(3, 4, 5);
        Triangulo t2 = new Triangulo(6, 8, 10);
        Triangulo t3 = new Triangulo(0, 0, 0);

        assertEquals(12.0, t1.calcularPerimetro(), 0.001);
        assertEquals(24.0, t2.calcularPerimetro(), 0.001);
        assertEquals(0.0, t3.calcularPerimetro(), 0.001);
    }
}