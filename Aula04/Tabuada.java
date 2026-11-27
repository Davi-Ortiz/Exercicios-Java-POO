import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int numero = entrada.nextInt();

        System.out.printf("%nTabuada do %d:%n", numero);
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%2d x %2d = %3d%n", numero, i, numero * i);
        }

        System.out.println("\nTabuadas de 1 a 10:");
        for (int tabuada = 1; tabuada <= 10; tabuada++) {
            System.out.printf("%nTabuada do %d:%n", tabuada);
            for (int multiplicador = 1; multiplicador <= 10; multiplicador++) {
                System.out.printf("%2d x %2d = %3d%n",
                        tabuada, multiplicador, tabuada * multiplicador);
            }
        }

        entrada.close();
    }
}
