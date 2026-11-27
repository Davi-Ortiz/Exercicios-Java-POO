package model;

import java.time.LocalDate;

public class Emprestimo {
    private int id;
    private ItemAcervo item;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucao;

    public Emprestimo(int id, ItemAcervo item, Usuario usuario, LocalDate inicio,
                      LocalDate prevista, LocalDate devolucao) {
        this.id = id;
        this.item = item;
        this.usuario = usuario;
        this.dataEmprestimo = inicio;
        this.dataDevolucaoPrevista = prevista;
        this.dataDevolucao = devolucao;
    }

    public int getId() { return id; }
    public ItemAcervo getItem() { return item; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public boolean isAtivo() { return dataDevolucao == null; }
    public void registrarDevolucao(LocalDate data) { dataDevolucao = data; }

    @Override
    public String toString() {
        return "#" + id + " | " + item.getTitulo() + " | " + usuario.getNome()
                + " | " + (isAtivo() ? "Em aberto" : "Devolvido em " + dataDevolucao);
    }
}
