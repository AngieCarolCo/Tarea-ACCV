package es.gva.edu.accv.tarea;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas funcionales de la clase Circulo.
 * @author Angie Carolina Correa Vélez
 */
public class CirculoTest {

    @Test
    public void testGetRadio() {
        Circulo c0 = new Circulo(0);
        Circulo c1 = new Circulo(1);
        Circulo c5 = new Circulo(5);

        assertEquals(0.0, c0.getRadio(), 0.001);
        assertEquals(1.0, c1.getRadio(), 0.001);
        assertEquals(5.0, c5.getRadio(), 0.001);
    }

    @Test
    public void testSetRadio() {
        Circulo c = new Circulo(5);

        c.setRadio(10);

        assertEquals(10.0, c.getRadio(), 0.001);
    }

    @Test
    public void testToString() {
        Circulo c = new Circulo(5);

        assertEquals("Circulo{radio=5.0}", c.toString());
    }

    @Test
    public void testCalcularArea() {
        Circulo c0 = new Circulo(0);
        Circulo c1 = new Circulo(1);
        Circulo c5 = new Circulo(5);

        assertEquals(0.0, c0.calcularArea(), 0.001);
        assertEquals(Math.PI, c1.calcularArea(), 0.001);
        assertEquals(25 * Math.PI, c5.calcularArea(), 0.001);
    }

    @Test
    public void testCalcularPerimetro() {
        Circulo c0 = new Circulo(0);
        Circulo c1 = new Circulo(1);
        Circulo c5 = new Circulo(5);

        assertEquals(0.0, c0.calcularPerimetro(), 0.001);
        assertEquals(2 * Math.PI, c1.calcularPerimetro(), 0.001);
        assertEquals(10 * Math.PI, c5.calcularPerimetro(), 0.001);
    }
}