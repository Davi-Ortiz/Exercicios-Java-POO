public class FolhaPagamento {
    public static void main(String[] args) {
        Funcionario[] funcionarios = {
            new Gerente("Roberta", "F001", 8000.00, 1000.00),
            new Vendedor("Lucas", "F002", 2500.00, 30000.00, 5.0),
            new Estagiario("Beatriz", "F003", 1500.00)
        };

        double total = 0.0;

        System.out.println("=== Folha de pagamento ===");
        for (Funcionario funcionario : funcionarios) {
            double salario = funcionario.calcularSalario();
            System.out.printf("%s (%s): R$ %.2f%n",
                    funcionario.getNome(), funcionario.getMatricula(), salario);
            total += salario;
        }

        System.out.printf("Total da folha: R$ %.2f%n", total);
    }
}
