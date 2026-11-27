package model;

public class Livro {
    private final String codigo;
    private final String titulo;
    private boolean disponivel;

    public Livro(String codigo, String titulo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("O código do livro é obrigatório.");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("O título do livro é obrigatório.");
        }
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponivel = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void emprestar() {
        if (!disponivel) {
            throw new IllegalStateException("Livro já emprestado.");
        }
        disponivel = false;
    }

    public void devolver() {
        if (disponivel) {
            throw new IllegalStateException("O livro já está disponível.");
        }
        disponivel = true;
    }

    @Override
    public String toString() {
        return codigo + " - " + titulo + " | "
                + (disponivel ? "Disponível" : "Emprestado");
    }
}
