public class Vendedor extends Funcionario {
    private double vendasDoMes;
    private double percentualComissao;

    public Vendedor(String nome, String matricula, double salarioBase,
                    double vendasDoMes, double percentualComissao) {
        super(nome, matricula, salarioBase);
        this.vendasDoMes = vendasDoMes;
        this.percentualComissao = percentualComissao;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (vendasDoMes * percentualComissao / 100.0);
    }
}
