public class TesteVeiculos {
    public static void main(String[] args) {
        Carro carro = new Carro("Toyota", "Corolla", 2022, 100000.00, 4);
        Moto moto = new Moto("Honda", "CB 500", 2023, 40000.00);

        System.out.printf("IPVA do carro: R$ %.2f%n", carro.calcularIpva());
        System.out.printf("IPVA da moto: R$ %.2f%n", moto.calcularIpva());
    }
}
