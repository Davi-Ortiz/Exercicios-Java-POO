import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListaDeCompras {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> compras = new ArrayList<>();

        System.out.println("Digite os itens da lista (digite 'fim' para encerrar):");
        while (true) {
            System.out.print("Item: ");
            String item = scanner.nextLine().trim();

            if (item.equalsIgnoreCase("fim")) {
                break;
            }
            if (!item.isEmpty()) {
                compras.add(item);
            }
        }

        System.out.println("\n=== Lista de compras ===");
        if (compras.isEmpty()) {
            System.out.println("A lista está vazia.");
        } else {
            for (int i = 0; i < compras.size(); i++) {
                System.out.println((i + 1) + ". " + compras.get(i));
            }
        }
        System.out.println("Total de itens: " + compras.size());

        System.out.print("\nDigite o nome do item que deseja remover: ");
        String itemRemover = scanner.nextLine().trim();

        boolean removido = false;
        for (int i = 0; i < compras.size(); i++) {
            if (compras.get(i).equalsIgnoreCase(itemRemover)) {
                compras.remove(i);
                removido = true;
                break;
            }
        }

        if (removido) {
            System.out.println("Item removido com sucesso.");
        } else {
            System.out.println("O item \"" + itemRemover + "\" não existe na lista.");
        }

        System.out.println("\n=== Lista atualizada ===");
        if (compras.isEmpty()) {
            System.out.println("A lista está vazia.");
        } else {
            for (int i = 0; i < compras.size(); i++) {
                System.out.println((i + 1) + ". " + compras.get(i));
            }
        }
        System.out.println("Total de itens: " + compras.size());
        scanner.close();
    }
}
