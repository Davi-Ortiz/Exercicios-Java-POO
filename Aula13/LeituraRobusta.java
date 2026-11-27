import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class LeituraRobusta {
    private static final Path ARQUIVO = Path.of("notas.csv");

    public static void main(String[] args) {
        criarArquivoDeExemploSeNecessario();

        List<String> boas = new ArrayList<>();
        List<String> ruins = new ArrayList<>();

        try {
            List<String> linhas = Files.readAllLines(ARQUIVO);
            for (int i = 0; i < linhas.size(); i++) {
                int numeroLinha = i + 1;
                String linha = linhas.get(i);

                if (linha.isBlank()) {
                    ruins.add("Linha " + numeroLinha + ": linha em branco");
                    continue;
                }

                String[] campos = linha.split(";", -1);
                if (campos.length != 2 || campos[0].isBlank() || campos[1].isBlank()) {
                    ruins.add("Linha " + numeroLinha + ": campo faltando ou quantidade incorreta");
                    continue;
                }

                try {
                    double nota = Double.parseDouble(campos[1].trim().replace(",", "."));
                    boas.add(campos[0].trim() + " -> " + nota);
                } catch (NumberFormatException e) {
                    ruins.add("Linha " + numeroLinha + ": nota inválida ('" + campos[1] + "')");
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler notas.csv: " + e.getMessage());
            return;
        }

        System.out.println("=== LINHAS VÁLIDAS ===");
        boas.forEach(System.out::println);
        System.out.println("\n=== LINHAS INVÁLIDAS ===");
        if (ruins.isEmpty()) System.out.println("Nenhuma linha inválida.");
        else ruins.forEach(System.out::println);
    }

    private static void criarArquivoDeExemploSeNecessario() {
        if (Files.exists(ARQUIVO)) return;
        List<String> exemplo = List.of(
                "Ana;8",
                "",
                "Bruno",
                "Carla;oito",
                "Daniel;9.5"
        );
        try {
            Files.write(ARQUIVO, exemplo, StandardOpenOption.CREATE_NEW);
        } catch (IOException e) {
            System.out.println("Não foi possível criar notas.csv: " + e.getMessage());
        }
    }
}
