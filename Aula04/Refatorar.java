public class Refatorar {
    public static void main(String[] args) {
        int[] valores = {4, 7, 2, 9, 3};
        int soma = calcularSoma(valores);
        int maior = encontrarMaior(valores);
        int pares = contarPares(valores);
        System.out.println(soma + " " + maior + " " + pares);
    }

    public static int calcularSoma(int[] valores) {
        int soma = 0;
        for (int valor : valores) {
            soma += valor;
        }
        return soma;
    }

    public static int encontrarMaior(int[] valores) {
        int maior = valores[0];
        for (int valor : valores) {
            if (valor > maior) {
                maior = valor;
            }
        }
        return maior;
    }

    public static int contarPares(int[] valores) {
        int pares = 0;
        for (int valor : valores) {
            if (valor % 2 == 0) {
                pares++;
            }
        }
        return pares;
    }
}
