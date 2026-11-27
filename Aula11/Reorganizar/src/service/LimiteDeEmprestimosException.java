package service;

public class LimiteDeEmprestimosException extends Exception {
    public LimiteDeEmprestimosException(int limite) {
        super("Limite de " + limite + " empréstimos por usuário atingido.");
    }
}
