package figuras.dosdimensiones.conicos;

public class Elipse {

    private double a;
    private double b;

    public Elipse(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double calcularArea() {
        return Math.PI * a * b;
    }
    
    
}