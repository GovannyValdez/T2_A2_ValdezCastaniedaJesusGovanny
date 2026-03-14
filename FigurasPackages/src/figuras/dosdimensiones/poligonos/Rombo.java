package figuras.dosdimensiones.poligonos;

public class Rombo {

    protected double diagonalMayor;
    protected double diagonalMenor;
    double lado;

    public Rombo(double dMayor, double dMenor, double lado) {
        this.diagonalMayor = dMayor;
        this.diagonalMenor = dMenor;
        this.lado = lado;
    }

    public double calcularArea() {
        return (diagonalMayor * diagonalMenor) / 2;
    }

    public double calcularPerimetro() {
        return lado * 4;
    }
}