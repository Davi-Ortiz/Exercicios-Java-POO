import java.util.Scanner;

public class FormasPagamento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor da compra: R$ ");
        double valor = scanner.nextDouble();

        if (valor < 0) {
            System.out.println("O valor da compra não pode ser negativo.");
            scanner.close();
            return;
        }

        Pagamento[] formas = {
            new Pix(),
            new CartaoCredito(3),
            new Boleto()
        };

        System.out.println("\n=== Comparação das formas de pagamento ===");
        for (Pagamento pagamento : formas) {
            double taxa = pagamento.calcularTaxa(valor);
            double total = valor + taxa;

            System.out.println(pagamento.descricao());
            System.out.printf("Taxa: R$ %.2f | Total: R$ %.2f%n", taxa, total);
        }

        scanner.close();
    }
}
