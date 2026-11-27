public class Triangulo extends Forma {
    private double ladoA;
    private double ladoB;
    private double ladoC;

    public Triangulo(double ladoA, double ladoB, double ladoC) {
        if (ladoA <= 0 || ladoB <= 0 || ladoC <= 0
                || ladoA + ladoB <= ladoC
                || ladoA + ladoC <= ladoB
                || ladoB + ladoC <= ladoA) {
            throw new IllegalArgumentException("Os lados não formam um triângulo válido.");
        }

        this.ladoA = ladoA;
        this.ladoB = ladoB;
        this.ladoC = ladoC;
    }

    @Override
    public double calcularArea() {
        // Fórmula de Heron.
        double semiperimetro = calcularPerimetro() / 2.0;
        return Math.sqrt(semiperimetro
                * (semiperimetro - ladoA)
                * (semiperimetro - ladoB)
                * (semiperimetro - ladoC));
    }

    @Override
    public double calcularPerimetro() {
        return ladoA + ladoB + ladoC;
    }
}
