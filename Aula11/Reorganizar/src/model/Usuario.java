package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Usuario {
    private final String nome;
    private final List<String> codigosEmprestados = new ArrayList<>();

    public Usuario(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do usuário é obrigatório.");
        }
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public int quantidadeEmprestada() {
        return codigosEmprestados.size();
    }

    public List<String> getCodigosEmprestados() {
        return Collections.unmodifiableList(codigosEmprestados);
    }

    public void registrarEmprestimo(String codigo) {
        codigosEmprestados.add(codigo);
    }

    public void registrarDevolucao(String codigo) {
        if (!codigosEmprestados.remove(codigo)) {
            throw new IllegalArgumentException("Este usuário não possui esse livro emprestado.");
        }
    }
}
