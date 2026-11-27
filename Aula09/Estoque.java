import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Estoque {
    private final Map<String, Produto> produtos = new HashMap<>();
    private final Set<String> categorias = new HashSet<>();

    public boolean cadastrarProduto(Produto produto) {
        if (produto == null || produtos.containsKey(produto.getCodigo())) {
            return false;
        }
        produtos.put(produto.getCodigo(), produto);
        categorias.add(produto.getCategoria());
        return true;
    }

    public boolean vender(String codigo, int quantidade) {
        Produto produto = produtos.get(codigo);
        if (produto == null || quantidade <= 0 || produto.getQuantidade() < quantidade) {
            return false;
        }
        produto.baixarEstoque(quantidade);
        return true;
    }

    public void relatorioEstoqueBaixo() {
        System.out.println("\n=== Produtos abaixo do estoque mínimo ===");
        boolean encontrou = false;
        for (Produto produto : produtos.values()) {
            if (produto.getQuantidade() < produto.getEstoqueMinimo()) {
                System.out.println(produto);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum produto está abaixo do mínimo.");
        }
    }

    public double calcularValorTotal() {
        double total = 0.0;
        for (Produto produto : produtos.values()) {
            total += produto.getValorEmEstoque();
        }
        return total;
    }

    public void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Estoque vazio.");
            return;
        }
        for (Produto produto : produtos.values()) {
            System.out.println(produto);
        }
    }

    public void listarCategorias() {
        System.out.println("Categorias cadastradas: " + categorias);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Estoque estoque = new Estoque();
        int opcao;

        do {
            System.out.println("\n=== CONTROLE DE ESTOQUE ===");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Registrar venda");
            System.out.println("3 - Listar produtos");
            System.out.println("4 - Relatório de estoque baixo");
            System.out.println("5 - Valor total do estoque");
            System.out.println("6 - Listar categorias");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Digite uma opção numérica: ");
                scanner.nextLine();
            }
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Código: ");
                    String codigo = scanner.nextLine().trim();
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine().trim();
                    System.out.print("Categoria: ");
                    String categoria = scanner.nextLine().trim();
                    int quantidade = lerInteiro(scanner, "Quantidade: ");
                    int minimo = lerInteiro(scanner, "Estoque mínimo: ");
                    double preco = lerDouble(scanner, "Preço unitário: R$ ");

                    if (codigo.isEmpty() || nome.isEmpty() || categoria.isEmpty()
                            || quantidade < 0 || minimo < 0 || preco < 0) {
                        System.out.println("Dados inválidos. Quantidade, mínimo e preço não podem ser negativos.");
                    } else {
                        Produto produto = new Produto(codigo, nome, categoria,
                                quantidade, minimo, preco);
                        if (estoque.cadastrarProduto(produto)) {
                            System.out.println("Produto cadastrado.");
                        } else {
                            System.out.println("Código já cadastrado. Produto não incluído.");
                        }
                    }
                    break;
                case 2:
                    System.out.print("Código do produto: ");
                    String codigoVenda = scanner.nextLine().trim();
                    int quantidadeVenda = lerInteiro(scanner, "Quantidade para venda: ");
                    if (estoque.vender(codigoVenda, quantidadeVenda)) {
                        System.out.println("Venda registrada e estoque atualizado.");
                    } else {
                        System.out.println("Venda recusada: produto inexistente, quantidade inválida ou estoque insuficiente.");
                    }
                    break;
                case 3:
                    estoque.listarProdutos();
                    break;
                case 4:
                    estoque.relatorioEstoqueBaixo();
                    break;
                case 5:
                    System.out.printf("Valor total do estoque: R$ %.2f%n",
                            estoque.calcularValorTotal());
                    break;
                case 6:
                    estoque.listarCategorias();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Valor inválido. " + mensagem);
            scanner.nextLine();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private static double lerDouble(Scanner scanner, String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextDouble()) {
            System.out.print("Valor inválido. " + mensagem);
            scanner.nextLine();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }
}
