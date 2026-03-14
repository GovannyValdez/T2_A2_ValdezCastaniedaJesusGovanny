import figuras.dosdimensiones.poligonos.Rombo;
import figuras.dosdimensiones.conicos.Circulo;
import figuras.tresdimensiones.Cono;

public class Principal {

    public static void main(String[] args) {

        Rombo r = new Rombo(10, 8, 6);
        System.out.println("Area del rombo: " + r.calcularArea());
        System.out.println("Perimetro del rombo: " + r.calcularPerimetro());

        Circulo c = new Circulo(5);
        System.out.println("Area del circulo: " + c.calcularArea());

        Cono cono = new Cono(4, 10);
        System.out.println("Volumen del cono: " + cono.calcularVolumen());
        
    }
}