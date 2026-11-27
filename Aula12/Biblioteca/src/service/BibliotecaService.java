package service;

import model.Emprestimo;
import model.ItemAcervo;
import model.Usuario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BibliotecaService {
    private final List<ItemAcervo> acervo = new ArrayList<>();
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();
    private int proximoEmprestimoId = 1;
    private static final double MULTA_POR_DIA = 2.0;

    /** Cadastra um item, desde que seu código ainda não exista. */
    public void cadastrarItem(ItemAcervo item) {
        if (buscarItemPorCodigo(item.getCodigo()) != null) {
            throw new IllegalArgumentException("Já existe item com esse código.");
        }
        acervo.add(item);
    }

    /** Cadastra um usuário, desde que seu identificador ainda não exista. */
    public void cadastrarUsuario(Usuario usuario) {
        if (buscarUsuarioPorId(usuario.getId()) != null) {
            throw new IllegalArgumentException("Já existe usuário com esse ID.");
        }
        usuarios.add(usuario);
    }

    /** Localiza um item pelo código; retorna null quando não encontrado. */
    public ItemAcervo buscarItemPorCodigo(String codigo) {
        return acervo.stream().filter(i -> i.getCodigo().equalsIgnoreCase(codigo))
                .findFirst().orElse(null);
    }

    /** Localiza um usuário pelo ID; retorna null quando não encontrado. */
    public Usuario buscarUsuarioPorId(int id) {
        return usuarios.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
    }

    /** Retorna itens cujo título contém o trecho informado, sem diferenciar maiúsculas. */
    public List<ItemAcervo> buscarPorTitulo(String trecho) {
        String termo = trecho.toLowerCase();
        return acervo.stream().filter(i -> i.getTitulo().toLowerCase().contains(termo))
                .collect(Collectors.toList());
    }

    /** Cria empréstimo com prazo de sete dias e atualiza a disponibilidade do item. */
    public Emprestimo emprestar(String codigoItem, int idUsuario) {
        ItemAcervo item = buscarItemPorCodigo(codigoItem);
        Usuario usuario = buscarUsuarioPorId(idUsuario);
        if (item == null || usuario == null) throw new IllegalArgumentException("Item ou usuário não encontrado.");
        if (!item.isDisponivel()) throw new IllegalStateException("Item indisponível.");
        if (!usuario.isAtivo()) throw new IllegalStateException("Usuário suspenso.");
        if (usuario.getMulta() > 0) throw new IllegalStateException("Usuário possui multa em aberto.");

        LocalDate hoje = LocalDate.now();
        Emprestimo e = new Emprestimo(proximoEmprestimoId++, item, usuario, hoje, hoje.plusDays(7));
        item.setDisponivel(false);
        emprestimos.add(e);
        return e;
    }

    /** Registra a devolução e aplica multa de R$ 2,00 por dia de atraso. */
    public void devolver(int idEmprestimo) {
        Emprestimo e = buscarEmprestimoPorId(idEmprestimo);
        if (e == null) throw new IllegalArgumentException("Empréstimo não encontrado.");
        if (!e.isAtivo()) throw new IllegalStateException("Empréstimo já devolvido.");

        LocalDate hoje = LocalDate.now();
        e.registrarDevolucao(hoje);
        e.getItem().setDisponivel(true);
        if (hoje.isAfter(e.getDataDevolucaoPrevista())) {
            long dias = java.time.temporal.ChronoUnit.DAYS.between(e.getDataDevolucaoPrevista(), hoje);
            e.getUsuario().setMulta(e.getUsuario().getMulta() + dias * MULTA_POR_DIA);
        }
    }

    /** Retorna empréstimos ativos com prazo vencido. */
    public List<Emprestimo> relatorioAtrasos() {
        return emprestimos.stream().filter(Emprestimo::isAtrasado).collect(Collectors.toList());
    }

    /** Retorna todo o histórico de empréstimos do usuário informado. */
    public List<Emprestimo> historicoUsuario(int idUsuario) {
        return emprestimos.stream().filter(e -> e.getUsuario().getId() == idUsuario)
                .collect(Collectors.toList());
    }

    /** Retorna cópia da lista de itens do acervo. */
    public List<ItemAcervo> listarAcervo() { return new ArrayList<>(acervo); }

    /** Retorna cópia da lista de usuários. */
    public List<Usuario> listarUsuarios() { return new ArrayList<>(usuarios); }

    /** Retorna cópia da lista de empréstimos. */
    public List<Emprestimo> listarEmprestimos() { return new ArrayList<>(emprestimos); }

    /** Localiza empréstimo pelo ID; retorna null quando não encontrado. */
    public Emprestimo buscarEmprestimoPorId(int id) {
        return emprestimos.stream().filter(e -> e.getId() == id).findFirst().orElse(null);
    }

    /** Atualiza o próximo ID após carregar empréstimos persistidos. */
    public void atualizarProximoId(int proximoId) { this.proximoEmprestimoId = proximoId; }
}
