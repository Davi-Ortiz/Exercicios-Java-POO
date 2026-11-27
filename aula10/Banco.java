import java.util.Scanner;

public class Banco {
    private double saldo;

    public Banco(double saldoInicial) {
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("O saldo inicial não pode ser negativo.");
        }
        saldo = saldoInicial;
    }

    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor < 0) {
            throw new IllegalArgumentException("O valor do saque não pode ser negativo.");
        }
        if (valor > saldo) {
            throw new SaldoInsuficienteException(saldo, valor);
        }
        saldo -= valor;
        System.out.printf("Saque de R$ %.2f realizado com sucesso.%n", valor);
    }

    public double getSaldo() {
        return saldo;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Banco conta = new Banco(500.00);

        System.out.printf("Saldo inicial: R$ %.2f%n", conta.getSaldo());

        // Os três saques demonstram: válido, valor negativo e valor maior que o saldo.
        double[] saques = {100.00, -20.00, 600.00};

        for (int i = 0; i < saques.length; i++) {
            System.out.printf("%nTentativa %d: saque de R$ %.2f%n", i + 1, saques[i]);
            try {
                conta.sacar(saques[i]);
            } catch (SaldoInsuficienteException e) {
                System.out.println(e.getMessage());
                System.out.printf("Faltam R$ %.2f.%n", e.getFalta());
            } catch (IllegalArgumentException e) {
                System.out.println("Operação inválida: " + e.getMessage());
            }

            System.out.printf("Saldo após a tentativa: R$ %.2f%n", conta.getSaldo());
        }

        System.out.println("\nO banco encerrou as tentativas sem interromper o programa.");
        sc.close();
    }
}
