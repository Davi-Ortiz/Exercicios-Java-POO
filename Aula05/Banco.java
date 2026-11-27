public class Banco {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Davi Ortiz", "12345-6", 500.00);

        conta.exibirExtrato();

        System.out.println("\n--- Saque com saldo suficiente ---");
        conta.sacar(150.00);
        conta.exibirExtrato();

        System.out.println("\n--- Saque sem saldo suficiente ---");
        conta.sacar(1000.00);
        conta.exibirExtrato();
    }
}
