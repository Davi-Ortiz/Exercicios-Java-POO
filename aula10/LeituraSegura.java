import java.util.Scanner;

public class LeituraSegura {

    public static int lerInteiro(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = sc.nextLine();

            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade = lerInteiro(sc, "Digite sua idade: ");
        int anoNascimento = lerInteiro(sc, "Digite seu ano de nascimento: ");

        System.out.println("Idade informada: " + idade);
        System.out.println("Ano de nascimento: " + anoNascimento);

        sc.close();
    }
}
