public class Estatisticas {
    public static void main(String[] args) {
        double[] notas = {8.5, 6.0, 9.5, 7.0, 4.5};

        System.out.printf("Maior nota: %.2f%n", calcularMaior(notas));
        System.out.printf("Menor nota: %.2f%n", calcularMenor(notas));
        System.out.printf("Soma das notas: %.2f%n", calcularSoma(notas));
        System.out.printf("Media das notas: %.2f%n", calcularMedia(notas));
    }

    public static double calcularMaior(double[] valores) {
        double maior = valores[0];
        for (double valor : valores) {
            if (valor > maior) {
                maior = valor;
            }
        }
        return maior;
    }

    public static double calcularMenor(double[] valores) {
        double menor = valores[0];
        for (double valor : valores) {
            if (valor < menor) {
                menor = valor;
            }
        }
        return menor;
    }

    public static double calcularSoma(double[] valores) {
        double soma = 0;
        for (double valor : valores) {
            soma += valor;
        }
        return soma;
    }

    public static double calcularMedia(double[] valores) {
        if (valores.length == 0) {
            return 0;
        }
        return calcularSoma(valores) / valores.length;
    }
}
