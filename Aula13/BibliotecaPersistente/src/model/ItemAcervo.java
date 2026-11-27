package model;

public class ItemAcervo {
    private String codigo;
    private String titulo;
    private boolean disponivel;

    public ItemAcervo(String codigo, String titulo) {
        this(codigo, titulo, true);
    }

    public ItemAcervo(String codigo, String titulo, boolean disponivel) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponivel = disponivel;
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        return codigo + " - " + titulo + " (" + (disponivel ? "Disponível" : "Emprestado") + ")";
    }
}
