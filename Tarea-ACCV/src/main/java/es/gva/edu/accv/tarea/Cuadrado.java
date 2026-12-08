package es.gva.edu.accv.tarea;

/**
 * Implementación de una figura geométrica tipo Cuadrado.
 * @author Angie Carolina Correa Vélez
 */
public class Cuadrado implements Figura {

    private int lado;

    // Constructor
    public Cuadrado(int lado) {
        this.lado = lado;
    }

    // Getter
    public int getLado() {
        return lado;
    }

    // Setter
    public void setLado(int lado) {
        this.lado = lado;
    }

    @Override
    public String toString() {
        return "Cuadrado{" + "lado=" + lado + '}';
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * lado;
    }
}