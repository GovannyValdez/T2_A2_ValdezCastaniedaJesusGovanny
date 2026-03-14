package figuras.tresdimensiones;

public class Piramide {

    private double areaBase;
    private double altura;

    public Piramide(double base, double h) {
        areaBase = base;
        altura = h;
    }

    public double calcularVolumen() {
        return (areaBase * altura) / 3;
    }
}