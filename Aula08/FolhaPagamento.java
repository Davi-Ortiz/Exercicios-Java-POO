public class FolhaPagamento {
    public static void main(String[] args) {
        Funcionario[] equipe = {
            new Gerente("Roberta", "F001", 8000.00, 1000.00),
            new Vendedor("Lucas", "F002", 2500.00, 30000.00, 5.0),
            new Estagiario("Beatriz", "F003", 1500.00)
        };

        double total = 0.0;

        for (Funcionario funcionario : equipe) {
            double salario = funcionario.calcularSalario();
            System.out.printf("%s: R$ %.2f%n", funcionario.getNome(), salario);
            total += salario;
        }

        System.out.printf("Total da folha: R$ %.2f%n", total);
    }
}
