public class CartaoCredito implements Pagamento {
    private int parcelas;

    public CartaoCredito(int parcelas) {
        if (parcelas < 1) {
            throw new IllegalArgumentException("A quantidade de parcelas deve ser pelo menos 1.");
        }
        this.parcelas = parcelas;
    }

    @Override
    public double calcularTaxa(double valor) {
        return valor * 0.035; // Taxa de 3,5%, independentemente do número de parcelas.
    }

    @Override
    public String descricao() {
        return "Cartão de crédito (" + parcelas + "x; taxa de 3,5%)";
    }

    public int getParcelas() {
        return parcelas;
    }
}
