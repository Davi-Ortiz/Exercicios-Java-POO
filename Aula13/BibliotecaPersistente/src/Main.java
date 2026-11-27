import model.ItemAcervo;
import model.Usuario;
import service.BibliotecaService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BibliotecaService biblioteca = new BibliotecaService();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean rodando = true;
            while (rodando) {
                System.out.println("\n=== BIBLIOTECA PERSISTENTE ===");
                System.out.println("1 - Cadastrar item");
                System.out.println("2 - Cadastrar usuário");
                System.out.println("3 - Listar acervo");
                System.out.println("4 - Listar usuários");
                System.out.println("5 - Realizar empréstimo");
                System.out.println("6 - Devolver empréstimo");
                System.out.println("7 - Listar empréstimos");
                System.out.println("0 - Sair");
                System.out.print("Opção: ");
                String opcao = scanner.nextLine();

                try {
                    switch (opcao) {
                        case "1" -> {
                            System.out.print("Código: ");
                            String codigo = scanner.nextLine();
                            System.out.print("Título: ");
                            String titulo = scanner.nextLine();
                            biblioteca.cadastrarItem(new ItemAcervo(codigo, titulo));
                            System.out.println("Item cadastrado e salvo.");
                        }
                        case "2" -> {
                            System.out.print("ID: ");
                            int id = Integer.parseInt(scanner.nextLine());
                            System.out.print("Nome: ");
                            biblioteca.cadastrarUsuario(new Usuario(id, scanner.nextLine()));
                            System.out.println("Usuário cadastrado e salvo.");
                        }
                        case "3" -> biblioteca.listarAcervo().forEach(System.out::println);
                        case "4" -> biblioteca.listarUsuarios().forEach(System.out::println);
                        case "5" -> {
                            System.out.print("Código do item: ");
                            String codigo = scanner.nextLine();
                            System.out.print("ID do usuário: ");
                            int id = Integer.parseInt(scanner.nextLine());
                            System.out.println("Criado: " + biblioteca.emprestar(codigo, id));
                        }
                        case "6" -> {
                            System.out.print("ID do empréstimo: ");
                            biblioteca.devolver(Integer.parseInt(scanner.nextLine()));
                            System.out.println("Devolução registrada e salva.");
                        }
                        case "7" -> biblioteca.listarEmprestimos().forEach(System.out::println);
                        case "0" -> rodando = false;
                        default -> System.out.println("Opção inválida.");
                    }
                } catch (RuntimeException e) {
                    System.out.println("Não foi possível concluir: " + e.getMessage());
                }
            }
        }
        System.out.println("Dados mantidos nos arquivos CSV.");
    }
}
