package app;

import java.util.Scanner;

import model.Livro;
import service.BibliotecaService;
import service.LimiteDeEmprestimosException;
import service.LivroIndisponivelException;
import service.LivroNaoEncontradoException;

public class BibliotecaApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BibliotecaService biblioteca = new BibliotecaService();
        boolean continuar = true;

        do {
            try {
                System.out.println("\n===== BIBLIOTECA =====");
                System.out.println("1 - Listar livros");
                System.out.println("2 - Emprestar livro");
                System.out.println("3 - Devolver livro");
                System.out.println("4 - Consultar empréstimos do usuário");
                System.out.println("0 - Sair");

                int opcao = lerInteiro(sc, "Opção: ");

                switch (opcao) {
                    case 1:
                        for (Livro livro : biblioteca.listarLivros()) {
                            System.out.println(livro);
                        }
                        break;
                    case 2: {
                        String usuario = lerTexto(sc, "Nome do usuário: ");
                        String codigo = lerTexto(sc, "Código do livro: ");
                        try {
                            biblioteca.emprestar(codigo, usuario);
                            System.out.println("Empréstimo realizado com sucesso.");
                        } catch (LivroNaoEncontradoException
                                 | LivroIndisponivelException
                                 | LimiteDeEmprestimosException e) {
                            System.out.println("Não foi possível emprestar: " + e.getMessage());
                        }
                        break;
                    }
                    case 3: {
                        String usuario = lerTexto(sc, "Nome do usuário: ");
                        String codigo = lerTexto(sc, "Código do livro: ");
                        try {
                            biblioteca.devolver(codigo, usuario);
                            System.out.println("Devolução realizada com sucesso.");
                        } catch (LivroNaoEncontradoException | IllegalArgumentException e) {
                            System.out.println("Não foi possível devolver: " + e.getMessage());
                        }
                        break;
                    }
                    case 4: {
                        String usuario = lerTexto(sc, "Nome do usuário: ");
                        System.out.println("Empréstimos ativos: "
                                + biblioteca.quantidadeEmprestada(usuario));
                        break;
                    }
                    case 0:
                        continuar = false;
                        System.out.println("Até logo!");
                        break;
                    default:
                        System.out.println("Opção inválida. Escolha uma opção do menu.");
                }
            } catch (RuntimeException e) {
                System.out.println("Entrada ou operação inválida: " + e.getMessage());
                System.out.println("O menu continuará funcionando.");
            }
        } while (continuar);

        sc.close();
    }

    private static int lerInteiro(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = sc.nextLine();
            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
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
            System.out.println("O campo não pode ficar vazio.");
        }
    }
}
