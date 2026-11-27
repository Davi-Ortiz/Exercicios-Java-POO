public class Referencia {
    public static void main(String[] args) {
        ContaBancaria primeiraVariavel =
                new ContaBancaria("Davi Ortiz", "12345-6", 200.00);

        ContaBancaria segundaVariavel = primeiraVariavel;

        segundaVariavel.depositar(100.00);
        primeiraVariavel.exibirExtrato();

        // As duas variaveis apontam para o mesmo objeto na memoria.
        // Por isso, o deposito feito por segundaVariavel altera o saldo
        // que vemos pela primeiraVariavel: o saldo exibido sera R$ 300,00.

        ContaBancaria contaNula = null;
        try {
            contaNula.exibirExtrato();
        } catch (NullPointerException e) {
            System.out.println("\nExcecao provocada de proposito:");
            System.out.println("NullPointerException: " + e.getMessage());
            // Em Java 14 ou superior, a mensagem esperada e:
            // Cannot invoke "ContaBancaria.exibirExtrato()" because "contaNula" is null
            // A mensagem detalhada pode variar conforme a versao/configuracao da JVM.
        }
    }
}
