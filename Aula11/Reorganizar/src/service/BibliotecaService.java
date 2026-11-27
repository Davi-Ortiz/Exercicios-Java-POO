package service;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

import model.Livro;
import model.Usuario;

public class BibliotecaService {
    private static final int LIMITE_EMPRESTIMOS = 3;

    private final Map<String, Livro> acervo = new LinkedHashMap<>();
    private final Map<String, Usuario> usuarios = new LinkedHashMap<>();

    public BibliotecaService() {
        cadastrarLivro(new Livro("101", "Dom Casmurro"));
        cadastrarLivro(new Livro("102", "O Cortiço"));
        cadastrarLivro(new Livro("103", "Capitães da Areia"));
        cadastrarLivro(new Livro("104", "A Hora da Estrela"));
        cadastrarLivro(new Livro("105", "Memórias Póstumas de Brás Cubas"));
    }

    public void cadastrarLivro(Livro livro) {
        if (acervo.containsKey(livro.getCodigo())) {
            throw new IllegalArgumentException("Já existe livro com esse código.");
        }
        acervo.put(livro.getCodigo(), livro);
    }

    public void emprestar(String codigo, String nomeUsuario)
            throws LivroNaoEncontradoException, LivroIndisponivelException,
                   LimiteDeEmprestimosException {
        Livro livro = acervo.get(codigo);
        if (livro == null) {
            throw new LivroNaoEncontradoException(codigo);
        }

        Usuario usuario = obterOuCriarUsuario(nomeUsuario);
        if (usuario.quantidadeEmprestada() >= LIMITE_EMPRESTIMOS) {
            throw new LimiteDeEmprestimosException(LIMITE_EMPRESTIMOS);
        }
        if (!livro.isDisponivel()) {
            throw new LivroIndisponivelException(livro.getTitulo());
        }

        livro.emprestar();
        usuario.registrarEmprestimo(codigo);
    }

    public void devolver(String codigo, String nomeUsuario)
            throws LivroNaoEncontradoException {
        Livro livro = acervo.get(codigo);
        if (livro == null) {
            throw new LivroNaoEncontradoException(codigo);
        }

        Usuario usuario = usuarios.get(normalizarNome(nomeUsuario));
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não possui empréstimos.");
        }

        usuario.registrarDevolucao(codigo);
        livro.devolver();
    }

    public Collection<Livro> listarLivros() {
        return java.util.Collections.unmodifiableCollection(acervo.values());
    }

    public int quantidadeEmprestada(String nomeUsuario) {
        Usuario usuario = usuarios.get(normalizarNome(nomeUsuario));
        return usuario == null ? 0 : usuario.quantidadeEmprestada();
    }

    private Usuario obterOuCriarUsuario(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Informe o nome do usuário.");
        }
        String chave = normalizarNome(nome);
        return usuarios.computeIfAbsent(chave, k -> new Usuario(nome.trim()));
    }

    private String normalizarNome(String nome) {
        if (nome == null) {
            return "";
        }
        return nome.trim().toLowerCase();
    }
}
