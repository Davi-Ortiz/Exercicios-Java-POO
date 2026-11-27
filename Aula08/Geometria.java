public class Geometria {
    public static void main(String[] args) {
        Forma[] formas = {
            new Circulo(3.0),
            new Retangulo(4.0, 5.0),
            new Triangulo(3.0, 4.0, 5.0)
        };

        double somaAreas = 0.0;

        for (Forma forma : formas) {
            System.out.printf("%s%n", forma);
            somaAreas += forma.calcularArea();
        }

        System.out.printf("Soma total das áreas: %.2f%n", somaAreas);
    }
}
