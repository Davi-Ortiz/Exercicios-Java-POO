public class Caixa {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria(500.00);

        System.out.printf("Saldo inicial: R$ %.2f%n", conta.getSaldo());

        try {
            conta.depositar(-50.00);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro no depósito: " + e.getMessage());
        }

        System.out.println("O programa continua após a tentativa inválida.");

        try {
            conta.sacar(700.00);
        } catch (IllegalStateException e) {
            System.out.println("Erro no saque: " + e.getMessage());
        }

        System.out.println("O programa continua após o saldo insuficiente.");

        try {
            conta.depositar(100.00);
            conta.sacar(200.00);
            System.out.println("Operação válida realizada.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Não foi possível concluir a operação: " + e.getMessage());
        }

        System.out.printf("Saldo final: R$ %.2f%n", conta.getSaldo());
    }
}
