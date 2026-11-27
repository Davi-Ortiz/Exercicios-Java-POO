public class Usuario {
    private final String nome;
    private final TipoUsuario tipo;
    private int itensEmprestados;

    public Usuario(String nome, TipoUsuario tipo) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo de usuário é obrigatório.");
        }
        this.nome = nome;
        this.tipo = tipo;
        this.itensEmprestados = 0;
    }

    public boolean podePegarEmprestado() {
        return itensEmprestados < tipo.getLimiteEmprestimos();
    }

    public void pegarEmprestado() {
        if (!podePegarEmprestado()) {
            throw new IllegalStateException("Limite de empréstimos atingido para "
                    + tipo + ": " + tipo.getLimiteEmprestimos());
        }
        itensEmprestados++;
    }

    public void devolver() {
        if (itensEmprestados == 0) {
            throw new IllegalStateException("Não há itens emprestados para devolver.");
        }
        itensEmprestados--;
    }

    public String getNome() {
        return nome;
    }

    public TipoUsuario getTipo() {
        return tipo;
    }

    public int getItensEmprestados() {
        return itensEmprestados;
    }

    public static void main(String[] args) {
        Usuario aluno = new Usuario("Ana", TipoUsuario.ALUNO);
        System.out.println(aluno.getNome() + " pode pegar até "
                + aluno.getTipo().getLimiteEmprestimos() + " itens.");

        for (int i = 0; i < 3; i++) {
            aluno.pegarEmprestado();
        }
        System.out.println("Itens emprestados: " + aluno.getItensEmprestados());

        try {
            aluno.pegarEmprestado();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}
