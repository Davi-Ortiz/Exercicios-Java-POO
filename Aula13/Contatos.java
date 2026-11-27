import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Contatos {
    private static final Path ARQUIVO = Path.of("contatos.csv");
    private final List<Contato> contatos = new ArrayList<>();

    public static void main(String[] args) {
        new Contatos().executar();
    }

    private void executar() {
        carregar();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean executando = true;
            while (executando) {
                System.out.println("\n=== CONTATOS ===");
                System.out.println("1 - Cadastrar");
                System.out.println("2 - Listar");
                System.out.println("0 - Salvar e sair");
                System.out.print("Opção: ");
                String opcao = scanner.nextLine();

                switch (opcao) {
                    case "1" -> cadastrar(scanner);
                    case "2" -> listar();
                    case "0" -> executando = false;
                    default -> System.out.println("Opção inválida.");
                }
            }
        }
        salvar();
        System.out.println("Contatos salvos. Até logo!");
    }

    private void cadastrar(Scanner scanner) {
        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine().trim();
        System.out.print("E-mail: ");
        String email = scanner.nextLine().trim();

        if (nome.isEmpty()) {
            System.out.println("O nome é obrigatório.");
            return;
        }
        contatos.add(new Contato(nome, telefone, email));
        System.out.println("Contato cadastrado.");
    }

    private void listar() {
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }
        contatos.forEach(System.out::println);
    }

    private void carregar() {
        if (!Files.exists(ARQUIVO)) return;
        try {
            for (String linha : Files.readAllLines(ARQUIVO)) {
                if (!linha.isBlank()) {
                    try { contatos.add(Contato.fromCsv(linha)); }
                    catch (IllegalArgumentException e) {
                        System.out.println("Linha ignorada no contatos.csv: " + linha);
                    }
                }
            }
            System.out.println(contatos.size() + " contato(s) carregado(s).");
        } catch (IOException e) {
            System.out.println("Erro ao carregar contatos: " + e.getMessage());
        }
    }

    private void salvar() {
        List<String> linhas = contatos.stream().map(Contato::toCsv).toList();
        try {
            Files.write(ARQUIVO, linhas, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.out.println("Erro ao salvar contatos: " + e.getMessage());
        }
    }
}
