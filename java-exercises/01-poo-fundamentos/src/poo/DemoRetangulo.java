package poo;

public class DemoRetangulo {
    public static void main(String[] args) {
        Retangulo retangulo1 = new Retangulo(5.0, 3.0);
        System.out.println("Retângulo 1 - Área: " + retangulo1.calcularArea()
                + ", Perímetro: " + retangulo1.calcularPerimetro());

        Retangulo retangulo2 = new Retangulo(4.0, 6.0);
        System.out.println("Retângulo 2 - Área: " + retangulo2.calcularArea()
                + ", Perímetro: " + retangulo2.calcularPerimetro());
    }
}
