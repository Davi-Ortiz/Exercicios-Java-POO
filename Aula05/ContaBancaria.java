public class ContaBancaria {
    private String titular;
    private String numero;
    private double saldo;

    public ContaBancaria(String titular, String numero, double saldoInicial) {
        this.titular = titular;
        this.numero = numero;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("Deposito de R$ %.2f realizado.%n", valor);
        } else {
            System.out.println("O valor do deposito deve ser maior que zero.");
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("O valor do saque deve ser maior que zero.");
        } else if (valor <= saldo) {
            saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado.%n", valor);
        } else {
            System.out.println("Saldo insuficiente. Saque nao realizado.");
        }
    }

    public void exibirExtrato() {
        System.out.println("\n===== EXTRATO BANCARIO =====");
        System.out.println("Titular: " + titular);
        System.out.println("Conta: " + numero);
        System.out.printf("Saldo: R$ %.2f%n", saldo);
    }
}
