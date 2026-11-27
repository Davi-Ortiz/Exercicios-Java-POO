package service;

public class LivroIndisponivelException extends Exception {
    public LivroIndisponivelException(String titulo) {
        super("O livro \"" + titulo + "\" não está disponível.");
    }
}
