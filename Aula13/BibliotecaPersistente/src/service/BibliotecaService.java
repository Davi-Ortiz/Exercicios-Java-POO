package service;

import model.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class BibliotecaService {
    private final List<ItemAcervo> acervo = new ArrayList<>();
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();
    private final Path pastaDados = Path.of("dados");
    private final Path arquivoAcervo = pastaDados.resolve("acervo.csv");
    private final Path arquivoUsuarios = pastaDados.resolve("usuarios.csv");
    private final Path arquivoEmprestimos = pastaDados.resolve("emprestimos.csv");
    private int proximoEmprestimoId = 1;

    public BibliotecaService() { carregar(); }

    public void cadastrarItem(ItemAcervo item) {
        if (buscarItem(item.getCodigo()) != null) throw new IllegalArgumentException("Código já cadastrado.");
        acervo.add(item);
        salvar();
    }

    public void cadastrarUsuario(Usuario usuario) {
        if (buscarUsuario(usuario.getId()) != null) throw new IllegalArgumentException("ID já cadastrado.");
        usuarios.add(usuario);
        salvar();
    }

    public Emprestimo emprestar(String codigo, int idUsuario) {
        ItemAcervo item = buscarItem(codigo);
        Usuario usuario = buscarUsuario(idUsuario);
        if (item == null || usuario == null) throw new IllegalArgumentException("Item ou usuário não encontrado.");
        if (!item.isDisponivel()) throw new IllegalStateException("Item indisponível.");
        if (!usuario.isAtivo()) throw new IllegalStateException("Usuário suspenso.");
        if (usuario.getMulta() > 0) throw new IllegalStateException("Usuário possui multa em aberto.");

        LocalDate hoje = LocalDate.now();
        Emprestimo e = new Emprestimo(proximoEmprestimoId++, item, usuario,
                hoje, hoje.plusDays(7), null);
        item.setDisponivel(false);
        emprestimos.add(e);
        salvar();
        return e;
    }

    public void devolver(int idEmprestimo) {
        Emprestimo e = emprestimos.stream().filter(x -> x.getId() == idEmprestimo)
                .findFirst().orElseThrow(() -> new IllegalArgumentException("Empréstimo não encontrado."));
        if (!e.isAtivo()) throw new IllegalStateException("Empréstimo já devolvido.");

        LocalDate hoje = LocalDate.now();
        e.registrarDevolucao(hoje);
        e.getItem().setDisponivel(true);
        if (hoje.isAfter(e.getDataDevolucaoPrevista())) {
            long dias = ChronoUnit.DAYS.between(e.getDataDevolucaoPrevista(), hoje);
            e.getUsuario().setMulta(e.getUsuario().getMulta() + dias * 2.0);
        }
        salvar();
    }

    public ItemAcervo buscarItem(String codigo) {
        return acervo.stream().filter(i -> i.getCodigo().equalsIgnoreCase(codigo)).findFirst().orElse(null);
    }

    public Usuario buscarUsuario(int id) {
        return usuarios.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
    }

    public List<ItemAcervo> listarAcervo() { return new ArrayList<>(acervo); }
    public List<Usuario> listarUsuarios() { return new ArrayList<>(usuarios); }
    public List<Emprestimo> listarEmprestimos() { return new ArrayList<>(emprestimos); }

    public void salvar() {
        try {
            Files.createDirectories(pastaDados);
            List<String> itens = new ArrayList<>();
            itens.add("codigo;titulo;disponivel");
            for (ItemAcervo i : acervo) itens.add(csv(i.getCodigo()) + ";" + csv(i.getTitulo()) + ";" + i.isDisponivel());

            List<String> pessoas = new ArrayList<>();
            pessoas.add("id;nome;multa;ativo");
            for (Usuario u : usuarios) pessoas.add(u.getId() + ";" + csv(u.getNome()) + ";" + u.getMulta() + ";" + u.isAtivo());

            List<String> emprestimosCsv = new ArrayList<>();
            emprestimosCsv.add("id;codigoItem;idUsuario;dataEmprestimo;dataPrevista;dataDevolucao");
            for (Emprestimo e : emprestimos) {
                emprestimosCsv.add(e.getId() + ";" + csv(e.getItem().getCodigo()) + ";"
                        + e.getUsuario().getId() + ";" + e.getDataEmprestimo() + ";"
                        + e.getDataDevolucaoPrevista() + ";"
                        + (e.getDataDevolucao() == null ? "" : e.getDataDevolucao()));
            }

            Files.write(arquivoAcervo, itens, StandardCharsets.UTF_8);
            Files.write(arquivoUsuarios, pessoas, StandardCharsets.UTF_8);
            Files.write(arquivoEmprestimos, emprestimosCsv, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException("Falha ao salvar os dados: " + e.getMessage(), e);
        }
    }

    private void carregar() {
        try {
            Files.createDirectories(pastaDados);
            carregarAcervo();
            carregarUsuarios();
            carregarEmprestimos();
        } catch (IOException e) {
            throw new IllegalStateException("Falha ao carregar os dados: " + e.getMessage(), e);
        }
    }

    private void carregarAcervo() throws IOException {
        if (!Files.exists(arquivoAcervo)) return;
        List<String> linhas = Files.readAllLines(arquivoAcervo, StandardCharsets.UTF_8);
        for (int n = 1; n < linhas.size(); n++) {
            String[] c = linhas.get(n).split(";", -1);
            if (c.length == 3) acervo.add(new ItemAcervo(c[0], c[1], Boolean.parseBoolean(c[2])));
        }
    }

    private void carregarUsuarios() throws IOException {
        if (!Files.exists(arquivoUsuarios)) return;
        List<String> linhas = Files.readAllLines(arquivoUsuarios, StandardCharsets.UTF_8);
        for (int n = 1; n < linhas.size(); n++) {
            String[] c = linhas.get(n).split(";", -1);
            if (c.length == 4) {
                usuarios.add(new Usuario(Integer.parseInt(c[0]), c[1],
                        Double.parseDouble(c[2]), Boolean.parseBoolean(c[3])));
            }
        }
    }

    private void carregarEmprestimos() throws IOException {
        if (!Files.exists(arquivoEmprestimos)) return;
        List<String> linhas = Files.readAllLines(arquivoEmprestimos, StandardCharsets.UTF_8);
        for (int n = 1; n < linhas.size(); n++) {
            String[] c = linhas.get(n).split(";", -1);
            if (c.length != 6) continue;

            ItemAcervo item = buscarItem(c[1]);
            Usuario usuario = buscarUsuario(Integer.parseInt(c[2]));
            if (item == null || usuario == null) {
                System.out.println("Empréstimo da linha " + (n + 1) + " ignorado: vínculo não encontrado.");
                continue;
            }
            LocalDate devolucao = c[5].isBlank() ? null : LocalDate.parse(c[5]);
            emprestimos.add(new Emprestimo(Integer.parseInt(c[0]), item, usuario,
                    LocalDate.parse(c[3]), LocalDate.parse(c[4]), devolucao));
            proximoEmprestimoId = Math.max(proximoEmprestimoId, Integer.parseInt(c[0]) + 1);
        }
    }

    private String csv(String valor) {
        return valor == null ? "" : valor.replace(";", ",").replace("\n", " ").trim();
    }
}
