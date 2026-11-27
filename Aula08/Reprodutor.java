public class Reprodutor {
    public static void main(String[] args) {
        Midia[] playlist = {
            new Musica("Noite Estrelada", 4, 8.5),
            new Podcast("Tecnologia em Debate", 35),
            new Video("Introdução ao Java", 18, 120.0),
            new Musica("Caminho do Sol", 3, 6.2)
        };

        System.out.println("=== Reproduzindo playlist ===");
        for (Midia midia : playlist) {
            midia.reproduzir();
        }

        System.out.println("\n=== Baixando mídias compatíveis ===");
        for (Midia midia : playlist) {
            /*
             * Aqui instanceof é justificável: a playlist é Midia[], mas nem
             * toda Midia implementa Baixavel (Podcast, por exemplo, não).
             * Precisamos testar a capacidade opcional antes de chamar baixar().
             * O pattern matching já declara a variável baixavel com o tipo correto.
             */
            if (midia instanceof Baixavel baixavel) {
                baixavel.baixar();
                System.out.printf("Tamanho: %.2f MB%n", baixavel.getTamanhoMb());
            }
        }
    }
}
