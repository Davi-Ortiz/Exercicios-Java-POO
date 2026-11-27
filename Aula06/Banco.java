public class Banco {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Davi Ortiz", "12345-6", 500.00);

        conta.depositar(150.00);
        conta.sacar(100.00);
        System.out.println(conta);
        System.out.printf("Saldo consultado pelo getter: R$ %.2f%n", conta.getSaldo());

        // A linha abaixo foi usada para testar o encapsulamento:
        // conta.saldo = 1000.00;
        //
        // Erro esperado do compilador (javac), pois saldo e private:
        // Banco.java:...: error: saldo has private access in ContaBancaria
        //         conta.saldo = 1000.00;
        //              ^
        // 1 error
        //
        // A linha fica comentada para que o projeto continue compilando.
    }
}
