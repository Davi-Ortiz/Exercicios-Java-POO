public class Geometria {
    public static void main(String[] args) {
        Retangulo[] retangulos = {
            new Retangulo(5.0, 3.0),
            new Retangulo(4.0, 4.0),
            new Retangulo(8.0, 2.5)
        };

        for (Retangulo retangulo : retangulos) {
            System.out.printf("Area: %.2f | Perimetro: %.2f | Quadrado: %s%n",
                    retangulo.calcularArea(),
                    retangulo.calcularPerimetro(),
                    retangulo.ehQuadrado() ? "Sim" : "Nao");
        }
    }
}
