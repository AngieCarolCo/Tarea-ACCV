package es.gva.edu.accv.tarea;

/**
 * Implementación de una figura geométrica tipo Circulo.
 * @author Angie Carolina Correa Vélez
 */
public class Circulo implements Figura {

    private double radio;

    // Constructor
    public Circulo(double radio) {
        this.radio = radio;
    }

    // Getter
    public double getRadio() {
        return radio;
    }

    // Setter
    public void setRadio(double radio) {
        this.radio = radio;
    }

    @Override
    public String toString() {
        return "Circulo{" + "radio=" + radio + '}';
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
}