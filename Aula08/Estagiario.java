public class Estagiario extends Funcionario {
    private double bolsaFixa;

    public Estagiario(String nome, String matricula, double bolsaFixa) {
        super(nome, matricula, 0.0);
        this.bolsaFixa = bolsaFixa;
    }

    @Override
    public double calcularSalario() {
        // Bolsa fixa; não há cálculo de 13º salário neste exercício.
        return bolsaFixa;
    }
}
