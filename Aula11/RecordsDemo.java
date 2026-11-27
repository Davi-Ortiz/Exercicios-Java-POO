public class RecordsDemo {
    public static void main(String[] args) {
        Coordenada pontoA = new Coordenada(-23.5505, -46.6333);
        Coordenada pontoB = new Coordenada(-23.5505, -46.6333);

        Endereco enderecoA = new Endereco(
                "Avenida Paulista, 1000", "São Paulo", "SP", "01310-100");
        Endereco enderecoB = new Endereco(
                "Avenida Paulista, 1000", "São Paulo", "SP", "01310-100");

        System.out.println("Coordenada: " + pontoA);
        System.out.println("Endereço: " + enderecoA);
        System.out.println("Coordenadas iguais? " + pontoA.equals(pontoB));
        System.out.println("Endereços iguais? " + enderecoA.equals(enderecoB));
    }
}
