package service;

public class LivroNaoEncontradoException extends Exception {
    public LivroNaoEncontradoException(String codigo) {
        super("Não existe livro cadastrado com o código: " + codigo);
    }
}
