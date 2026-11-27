import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Agenda {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, String> contatos = new TreeMap<>();
        int opcao;

        do {
            System.out.println("\n=== AGENDA ===");
            System.out.println("1 - Adicionar contato");
            System.out.println("2 - Buscar contato");
            System.out.println("3 - Remover contato");
            System.out.println("4 - Listar todos");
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
                    System.out.print("Nome: ");
                    String nomeAdicionar = scanner.nextLine().trim();
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine().trim();
                    if (nomeAdicionar.isEmpty() || telefone.isEmpty()) {
                        System.out.println("Nome e telefone não podem ficar vazios.");
                    } else {
                        contatos.put(nomeAdicionar, telefone);
                        System.out.println("Contato salvo.");
                    }
                    break;
                case 2:
                    System.out.print("Nome para buscar: ");
                    String nomeBusca = scanner.nextLine().trim();
                    String telefoneEncontrado = contatos.get(nomeBusca);
                    if (telefoneEncontrado == null) {
                        System.out.println("Contato não encontrado.");
                    } else {
                        System.out.println(nomeBusca + ": " + telefoneEncontrado);
                    }
                    break;
                case 3:
                    System.out.print("Nome para remover: ");
                    String nomeRemover = scanner.nextLine().trim();
                    if (contatos.remove(nomeRemover) != null) {
                        System.out.println("Contato removido.");
                    } else {
                        System.out.println("Contato não encontrado.");
                    }
                    break;
                case 4:
                    if (contatos.isEmpty()) {
                        System.out.println("A agenda está vazia.");
                    } else {
                        System.out.println("=== Contatos ===");
                        for (Map.Entry<String, String> contato : contatos.entrySet()) {
                            System.out.println(contato.getKey() + " - " + contato.getValue());
                        }
                    }
                    break;
                case 0:
                    System.out.println("Encerrando a agenda.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
