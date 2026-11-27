public class Estagiario extends Funcionario {
    private double bolsaFixa;

    public Estagiario(String nome, String matricula, double bolsaFixa) {
        super(nome, matricula, 0.0);
        this.bolsaFixa = bolsaFixa;
    }

    @Override
    public double calcularSalario() {
        // A remuneração do estagiário é a bolsa fixa; não há cálculo de 13º.
        return bolsaFixa;
    }
}
