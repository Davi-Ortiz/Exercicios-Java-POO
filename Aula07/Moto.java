public class Moto extends Veiculo {
    public Moto(String marca, String modelo, int ano, double valor) {
        super(marca, modelo, ano, valor);
    }

    @Override
    public double calcularIpva() {
        return getValor() * 0.02; // 2% do valor da moto
    }
}
