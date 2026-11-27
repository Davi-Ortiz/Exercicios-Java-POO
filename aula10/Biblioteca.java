import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Biblioteca {
    private static final int LIMITE_EMPRESTIMOS = 3;

    private final Map<String, Livro> livros = new HashMap<>();
    private final Map<String, List<String>> emprestimosPorUsuario = new HashMap<>();

    private static class Livro {
        private final String titulo;
        private boolean disponivel;

        private Livro(String titulo) {
            this.titulo = titulo;
            this.disponivel = true;
        }
    }

    public Biblioteca() {
        // Acervo inicial para permitir testar o sistema imediatamente.
        adicionarLivro("101", "Dom Casmurro");
        adicionarLivro("102", "O Cortiço");
        adicionarLivro("103", "Capitães da Areia");
        adicionarLivro("104", "A Hora da Estrela");
        adicionarLivro("105", "Memórias Póstumas de Brás Cubas");
    }

    private void adicionarLivro(String codigo, String titulo) {
        livros.put(codigo, new Livro(titulo));
    }

    public void emprestar(String codigo, String usuario)
            throws LivroNaoEncontradoException,
                   LivroIndisponivelException,
                   LimiteDeEmprestimosException {

        if (codigo == null || !livros.containsKey(codigo)) {
            throw new LivroNaoEncontradoException(codigo);
        }

        Livro livro = livros.get(codigo);
        if (!livro.disponivel) {
            throw new LivroIndisponivelException(livro.titulo);
        }

        List<String> livrosDoUsuario =
                emprestimosPorUsuario.computeIfAbsent(usuario, chave -> new ArrayList<>());

        if (livrosDoUsuario.size() >= LIMITE_EMPRESTIMOS) {
            throw new LimiteDeEmprestimosException(LIMITE_EMPRESTIMOS);
        }

        livro.disponivel = false;
        livrosDoUsuario.add(codigo);
        System.out.println("Empréstimo realizado: " + livro.titulo
                + " (usuário: " + usuario + ").");
    }

    public void devolver(String codigo, String usuario)
            throws LivroNaoEncontradoException, IllegalArgumentException {

        if (codigo == null || !livros.containsKey(codigo)) {
            throw new LivroNaoEncontradoException(codigo);
        }

        List<String> livrosDoUsuario = emprestimosPorUsuario.get(usuario);
        if (livrosDoUsuario == null || !livrosDoUsuario.remove(codigo)) {
            throw new IllegalArgumentException(
                    "Esse usuário não possui o livro informado emprestado.");
        }

        livros.get(codigo).disponivel = true;
        System.out.println("Devolução realizada: " + livros.get(codigo).titulo + ".");
    }

    public void listarLivros() {
        System.out.println("\n=== ACERVO ===");
        for (Map.Entry<String, Livro> entrada : livros.entrySet()) {
            Livro livro = entrada.getValue();
            System.out.println(entrada.getKey() + " - " + livro.titulo
                    + " | " + (livro.disponivel ? "Disponível" : "Emprestado"));
        }
    }

    public void listarEmprestimos(String usuario) {
        List<String> codigos = emprestimosPorUsuario.get(usuario);
        if (codigos == null || codigos.isEmpty()) {
            System.out.println("Esse usuário não possui empréstimos ativos.");
            return;
        }

        System.out.println("Empréstimos de " + usuario + ":");
        for (String codigo : codigos) {
            System.out.println("- " + livros.get(codigo).titulo + " (código " + codigo + ")");
        }
    }

    private static int lerOpcao(Scanner sc) {
        while (true) {
            System.out.print("Opção: ");
            String entrada = sc.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida. Digite um número do menu.");
            }
        }
    }

    private static String lerTexto(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = sc.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("O campo não pode ficar vazio. Tente novamente.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        boolean continuar = true;

        do {
            try {
                System.out.println("\n===== SISTEMA DA BIBLIOTECA =====");
                System.out.println("1 - Listar livros");
                System.out.println("2 - Emprestar livro");
                System.out.println("3 - Devolver livro");
                System.out.println("4 - Ver empréstimos de um usuário");
                System.out.println("0 - Sair");

                int opcao = lerOpcao(sc);

                switch (opcao) {
                    case 1:
                        biblioteca.listarLivros();
                        break;
                    case 2: {
                        String usuario = lerTexto(sc, "Nome do usuário: ");
                        String codigo = lerTexto(sc, "Código do livro: ");
                        try {
                            biblioteca.emprestar(codigo, usuario);
                        } catch (LivroNaoEncontradoException
                                 | LivroIndisponivelException
                                 | LimiteDeEmprestimosException e) {
                            System.out.println("Não foi possível realizar o empréstimo: "
                                    + e.getMessage());
                        }
                        break;
                    }
                    case 3: {
                        String usuario = lerTexto(sc, "Nome do usuário: ");
                        String codigo = lerTexto(sc, "Código do livro: ");
                        try {
                            biblioteca.devolver(codigo, usuario);
                        } catch (LivroNaoEncontradoException | IllegalArgumentException e) {
                            System.out.println("Não foi possível devolver: " + e.getMessage());
                        }
                        break;
                    }
                    case 4: {
                        String usuario = lerTexto(sc, "Nome do usuário: ");
                        biblioteca.listarEmprestimos(usuario);
                        break;
                    }
                    case 0:
                        continuar = false;
                        System.out.println("Sistema encerrado. Até logo!");
                        break;
                    default:
                        System.out.println("Opção inexistente. Escolha uma opção do menu.");
                }
            } catch (Exception e) {
                // Proteção adicional: uma entrada ou falha inesperada não encerra o menu.
                System.out.println("Ocorreu um problema: " + e.getMessage());
                System.out.println("O sistema continuará funcionando.");
            }
        } while (continuar);

        sc.close();
    }
}
