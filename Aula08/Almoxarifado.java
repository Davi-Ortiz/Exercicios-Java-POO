public class Almoxarifado {
    public static void emprestarTodos(Emprestavel[] itens, String responsavel) {
        for (Emprestavel item : itens) {
            item.emprestar(responsavel);
        }
    }

    public static void main(String[] args) {
        Emprestavel[] itens = {
            new Livro("Introdução à Programação Java"),
            new Projetor("PROJ-014"),
            new Livro("Estruturas de Dados")
        };

        emprestarTodos(itens, "Davi");
    }
}
