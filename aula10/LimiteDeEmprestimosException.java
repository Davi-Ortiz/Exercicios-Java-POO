public class LimiteDeEmprestimosException extends Exception {
    public LimiteDeEmprestimosException(int limite) {
        super("Limite de empréstimos atingido. Cada usuário pode pegar até "
                + limite + " livros emprestados.");
    }
}
