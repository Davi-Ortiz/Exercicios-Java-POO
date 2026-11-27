public class Produto {
    private String codigo;
    private String nome;
    private String categoria;
    private int quantidade;
    private int estoqueMinimo;
    private double preco;

    public Produto(String codigo, String nome, String categoria,
                   int quantidade, int estoqueMinimo, double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.categoria = categoria;
        this.quantidade = quantidade;
        this.estoqueMinimo = estoqueMinimo;
        this.preco = preco;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public int getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public double getPreco() {
        return preco;
    }

    public void baixarEstoque(int quantidadeVendida) {
        quantidade -= quantidadeVendida;
    }

    public double getValorEmEstoque() {
        return quantidade * preco;
    }

    @Override
    public String toString() {
        return "Código: " + codigo
                + " | Produto: " + nome
                + " | Categoria: " + categoria
                + " | Quantidade: " + quantidade
                + " | Mínimo: " + estoqueMinimo
                + " | Preço unitário: R$ " + String.format("%.2f", preco);
    }
}
