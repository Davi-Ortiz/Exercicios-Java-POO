import model.ItemAcervo;
import model.Usuario;
import service.BibliotecaService;

public class Main {
    public static void main(String[] args) {
        BibliotecaService biblioteca = new BibliotecaService();

        biblioteca.cadastrarItem(new ItemAcervo("L001", "Java: Como Programar"));
        biblioteca.cadastrarItem(new ItemAcervo("L002", "Lógica de Programação"));
        biblioteca.cadastrarUsuario(new Usuario(1, "Ana"));
        biblioteca.cadastrarUsuario(new Usuario(2, "Carlos"));

        System.out.println("=== ACERVO ===");
        biblioteca.listarAcervo().forEach(System.out::println);

        System.out.println("\n=== BUSCA POR TÍTULO ===");
        biblioteca.buscarPorTitulo("java").forEach(System.out::println);

        System.out.println("\n=== NOVO EMPRÉSTIMO ===");
        System.out.println(biblioteca.emprestar("L001", 1));

        System.out.println("\n=== HISTÓRICO DA USUÁRIA 1 ===");
        biblioteca.historicoUsuario(1).forEach(System.out::println);
    }
}
