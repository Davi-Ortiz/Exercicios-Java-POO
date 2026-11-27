import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[] historico = new double[10];
        int quantidadeResultados = 0;
        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Somar");
            System.out.println("2 - Ver historico de resultados");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o primeiro numero: ");
                    double numero1 = entrada.nextDouble();
                    System.out.print("Digite o segundo numero: ");
                    double numero2 = entrada.nextDouble();

                    double resultado = numero1 + numero2;
                    System.out.printf("Resultado: %.2f%n", resultado);

                    if (quantidadeResultados < historico.length) {
                        historico[quantidadeResultados] = resultado;
                        quantidadeResultados++;
                    } else {
                        System.out.println("Historico cheio! O resultado foi calculado, mas nao foi armazenado.");
                    }
                    break;

                case 2:
                    if (quantidadeResultados == 0) {
                        System.out.println("Nenhum resultado armazenado.");
                    } else {
                        System.out.println("Historico:");
                        for (int i = 0; i < quantidadeResultados; i++) {
                            System.out.printf("%d) %.2f%n", i + 1, historico[i]);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
        } while (opcao != 0);

        entrada.close();
    }
}
