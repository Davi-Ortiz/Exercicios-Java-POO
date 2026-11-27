package model;

import java.time.LocalDate;

public class Emprestimo {
    private int id;
    private ItemAcervo item;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucao;

    public Emprestimo(int id, ItemAcervo item, Usuario usuario,
                      LocalDate dataEmprestimo, LocalDate dataDevolucaoPrevista) {
        this.id = id;
        this.item = item;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }

    public int getId() { return id; }
    public ItemAcervo getItem() { return item; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public boolean isAtivo() { return dataDevolucao == null; }
    public void registrarDevolucao(LocalDate data) { this.dataDevolucao = data; }

    public boolean isAtrasado() {
        return isAtivo() && LocalDate.now().isAfter(dataDevolucaoPrevista);
    }

    @Override
    public String toString() {
        return "Empréstimo #" + id + " | " + item.getTitulo() + " | "
                + usuario.getNome() + " | Prevista: " + dataDevolucaoPrevista
                + " | " + (isAtivo() ? "Em aberto" : "Devolvido em " + dataDevolucao);
    }
}
