public class SaldoInsuficienteException extends Exception {
    private final double falta;

    public SaldoInsuficienteException(double saldo, double valorSolicitado) {
        super(String.format(
                "Saldo insuficiente. Saldo atual: R$ %.2f; saque solicitado: R$ %.2f.",
                saldo, valorSolicitado));
        this.falta = valorSolicitado - saldo;
    }

    public double getFalta() {
        return falta;
    }
}
