public class Produto {
    private String nome;
    private double preco;
    private int estoque;

    public Produto(String nome, double preco, int estoque) {
        if (preco <= 0) {
            throw new IllegalArgumentException("Preco deve ser maior que zero.");
        }
        if (estoque < 0) {
            throw new IllegalArgumentException("Estoque nao pode ser negativo.");
        }
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setPreco(double novoPreco) {
        if (novoPreco <= 0) {
            System.out.println("Preco invalido: informe um valor maior que zero.");
            return;
        }
        preco = novoPreco;
    }

    public void reporEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("A reposicao deve ser maior que zero.");
            return;
        }
        estoque += quantidade;
    }

    public boolean vender(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("A quantidade da venda deve ser maior que zero.");
            return false;
        }
        if (quantidade > estoque) {
            System.out.println("Venda nao realizada: estoque insuficiente.");
            return false;
        }
        estoque -= quantidade;
        System.out.printf("Venda realizada: %d unidade(s) de %s.%n", quantidade, nome);
        return true;
    }

    @Override
    public String toString() {
        return String.format("Produto: %s | Preco: R$ %.2f | Estoque: %d",
                nome, preco, estoque);
    }
}
