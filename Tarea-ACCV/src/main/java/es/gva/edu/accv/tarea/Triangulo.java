package es.gva.edu.accv.tarea;

/**
 * Implementación de una figura geométrica tipo Triangulo.
 * @author Angie Carolina Correa Vélez
 */
public class Triangulo implements Figura {

    private double lado1;
    private double lado2;
    private double lado3;

    // Constructor
    public Triangulo(double lado1, double lado2, double lado3) {
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    // Getters
    public double getLado1() {
        return lado1;
    }

    public double getLado2() {
        return lado2;
    }

    public double getLado3() {
        return lado3;
    }

    // Setters
    public void setLado1(double lado1) {
        this.lado1 = lado1;
    }

    public void setLado2(double lado2) {
        this.lado2 = lado2;
    }

    public void setLado3(double lado3) {
        this.lado3 = lado3;
    }

    @Override
    public String toString() {
        return "Triangulo{" + "lado1=" + lado1
                + ", lado2=" + lado2
                + ", lado3=" + lado3 + '}';
    }

    @Override
    public double calcularArea() {
        double s = calcularPerimetro() / 2;

        return Math.sqrt(s * (s - lado1)
                * (s - lado2) * (s - lado3));
    }

    @Override
    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }
}