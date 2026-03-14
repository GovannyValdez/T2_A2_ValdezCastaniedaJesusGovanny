package figuras.dosdimensiones.conicos;

public class Circulo {

    private double radio;

    public Circulo(double r) {
        radio = r;
    }

    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
    
}