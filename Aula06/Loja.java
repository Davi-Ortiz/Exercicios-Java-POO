public class Loja {
    public static void main(String[] args) {
        System.out.println("--- Teste de preco invalido ---");
        try {
            Produto produtoInvalido = new Produto("Teclado", -50.00, 10);
            System.out.println(produtoInvalido);
        } catch (IllegalArgumentException e) {
            System.out.println("Produto nao criado: " + e.getMessage());
        }

        System.out.println("\n--- Teste de venda maior que o estoque ---");
        Produto produto = new Produto("Mouse", 79.90, 5);
        System.out.println(produto);
        produto.vender(8);
        System.out.println(produto);

        System.out.println("\n--- Teste de venda valida ---");
        produto.vender(3);
        System.out.println(produto);
    }
}
