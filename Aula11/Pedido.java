public class Pedido {
    private final String codigo;
    private StatusPedido status;

    public Pedido(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("O código do pedido é obrigatório.");
        }
        this.codigo = codigo;
        this.status = StatusPedido.AGUARDANDO;
    }

    public String getCodigo() {
        return codigo;
    }

    public StatusPedido getStatus() {
        return status;
    }

    /**
     * Avança o pedido para uma transição permitida.
     *
     * @param novoStatus próximo status desejado
     * @throws IllegalArgumentException se o novo status for nulo
     * @throws IllegalStateException se a transição não for permitida
     */
    public void avancarPara(StatusPedido novoStatus) {
        if (novoStatus == null) {
            throw new IllegalArgumentException("O status não pode ser nulo.");
        }

        boolean permitido =
                (status == StatusPedido.AGUARDANDO
                        && (novoStatus == StatusPedido.PAGO
                            || novoStatus == StatusPedido.CANCELADO))
                || (status == StatusPedido.PAGO
                        && (novoStatus == StatusPedido.ENVIADO
                            || novoStatus == StatusPedido.CANCELADO))
                || (status == StatusPedido.ENVIADO
                        && novoStatus == StatusPedido.ENTREGUE);

        if (!permitido) {
            throw new IllegalStateException(
                    "Transição inválida: " + status + " -> " + novoStatus);
        }
        status = novoStatus;
    }

    @Override
    public String toString() {
        return "Pedido " + codigo + " | Status: " + status;
    }

    public static void main(String[] args) {
        Pedido pedido = new Pedido("P-1001");
        System.out.println(pedido);
        pedido.avancarPara(StatusPedido.PAGO);
        pedido.avancarPara(StatusPedido.ENVIADO);
        pedido.avancarPara(StatusPedido.ENTREGUE);
        System.out.println(pedido);

        try {
            pedido.avancarPara(StatusPedido.CANCELADO);
        } catch (IllegalStateException e) {
            System.out.println("Falha esperada: " + e.getMessage());
        }
    }
}
