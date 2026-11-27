public class Livro implements Emprestavel {
    private String titulo;
    private boolean emprestado;

    public Livro(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public void emprestar(String responsavel) {
        if (emprestado) {
            System.out.println("Livro \"" + titulo + "\" já está emprestado.");
            return;
        }
        emprestado = true;
        System.out.println("Livro \"" + titulo + "\" emprestado para " + responsavel + ".");
    }

    @Override
    public void devolver() {
        emprestado = false;
        System.out.println("Livro \"" + titulo + "\" devolvido.");
    }
}
