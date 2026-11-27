import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Diario {
    private static final Path ARQUIVO = Path.of("diario.txt");
    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public static void main(String[] args) {
        System.out.println("=== MEU DIÁRIO ===");
        mostrarEntradas();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("\nDigite uma frase para registrar: ");
            String frase = scanner.nextLine().trim();

            if (frase.isEmpty()) {
                System.out.println("Nenhuma frase foi registrada.");
                return;
            }

            String registro = LocalDateTime.now().format(FORMATO) + " - " + frase;
            try (BufferedWriter writer = Files.newBufferedWriter(
                    ARQUIVO, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
                writer.write(registro);
                writer.newLine();
            }
            System.out.println("Entrada adicionada ao diário.");
        } catch (IOException e) {
            System.out.println("Erro ao acessar o diário: " + e.getMessage());
        }
    }

    private static void mostrarEntradas() {
        if (!Files.exists(ARQUIVO)) {
            System.out.println("Ainda não há entradas no diário.");
            return;
        }
        try (BufferedReader reader = Files.newBufferedReader(ARQUIVO)) {
            String linha;
            while ((linha = reader.readLine()) != null) System.out.println(linha);
        } catch (IOException e) {
            System.out.println("Não foi possível ler o diário: " + e.getMessage());
        }
    }
}
