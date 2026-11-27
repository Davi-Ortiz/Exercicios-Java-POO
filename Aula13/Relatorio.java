import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Relatorio {
    private static final Path ENTRADA = Path.of("vendas.csv");
    private static final Path SAIDA = Path.of("relatorio.txt");

    private static class Venda {
        String produto;
        int quantidade;
        double valorUnitario;

        Venda(String produto, int quantidade, double valorUnitario) {
            this.produto = produto;
            this.quantidade = quantidade;
            this.valorUnitario = valorUnitario;
        }

        double total() { return quantidade * valorUnitario; }
    }

    public static void main(String[] args) {
        List<Venda> vendas = new ArrayList<>();
        Map<String, Integer> unidadesPorProduto = new HashMap<>();

        try {
            List<String> linhas = Files.readAllLines(ENTRADA);
            for (int i = 1; i < linhas.size(); i++) {
                if (linhas.get(i).isBlank()) continue;
                String[] c = linhas.get(i).split(";", -1);
                if (c.length != 3) {
                    System.out.println("Linha " + (i + 1) + " ignorada: formato inválido.");
                    continue;
                }
                try {
                    Venda venda = new Venda(c[0].trim(),
                            Integer.parseInt(c[1].trim()),
                            Double.parseDouble(c[2].trim().replace(",", ".")));
                    if (venda.quantidade < 0 || venda.valorUnitario < 0) {
                        System.out.println("Linha " + (i + 1) + " ignorada: valores negativos.");
                        continue;
                    }
                    vendas.add(venda);
                    unidadesPorProduto.merge(venda.produto, venda.quantidade, Integer::sum);
                } catch (NumberFormatException e) {
                    System.out.println("Linha " + (i + 1) + " ignorada: número inválido.");
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler vendas.csv: " + e.getMessage());
            return;
        }

        if (vendas.isEmpty()) {
            System.out.println("Não há vendas válidas para gerar relatório.");
            return;
        }

        double totalGeral = vendas.stream().mapToDouble(Venda::total).sum();
        int quantidadeVendas = vendas.size();
        double mediaPorVenda = totalGeral / quantidadeVendas;
        String maisVendido = unidadesPorProduto.entrySet().stream()
                .max(Map.Entry.comparingByValue()).orElseThrow().getKey();
        int unidadesMaisVendidas = unidadesPorProduto.get(maisVendido);

        String relatorio = String.format(Locale.forLanguageTag("pt-BR"),
                "========== RELATÓRIO DE VENDAS ==========\n"
                + "Quantidade de registros: %d\n"
                + "Total geral: R$ %.2f\n"
                + "Produto mais vendido: %s (%d unidades)\n"
                + "Média por venda: R$ %.2f\n"
                + "=========================================\n",
                quantidadeVendas, totalGeral, maisVendido, unidadesMaisVendidas, mediaPorVenda);

        try {
            Files.writeString(SAIDA, relatorio, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println(relatorio);
            System.out.println("Relatório gravado em " + SAIDA.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Erro ao gravar relatório: " + e.getMessage());
        }
    }
}
