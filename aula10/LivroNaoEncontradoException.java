public class LivroNaoEncontradoException extends Exception {
    public LivroNaoEncontradoException(String identificador) {
        super("Livro não encontrado: " + identificador);
    }
}
