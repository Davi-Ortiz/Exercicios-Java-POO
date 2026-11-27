public class Boleto implements Pagamento {
    private static final double TAXA_FIXA = 2.50;

    @Override
    public double calcularTaxa(double valor) {
        return TAXA_FIXA;
    }

    @Override
    public String descricao() {
        return "Boleto (taxa fixa de R$ 2,50)";
    }
}
