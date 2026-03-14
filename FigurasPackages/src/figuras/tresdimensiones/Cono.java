package figuras.tresdimensiones;

public class Cono {

    private double radio;
    private double altura;

    public Cono(double r, double h) {
        radio = r;
        altura = h;
    }

    public double calcularVolumen() {
        return (Math.PI * radio * radio * altura) / 3;
    }
}