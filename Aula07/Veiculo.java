public class Veiculo {
    private String marca;
    private String modelo;
    private int ano;
    private double valor;

    public Veiculo(String marca, String modelo, int ano, double valor) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.valor = valor;
    }

    public double calcularIpva() {
        return valor * 0.04; // 4% do valor do veículo
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public double getValor() {
        return valor;
    }
}
