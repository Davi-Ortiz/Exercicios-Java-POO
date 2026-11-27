public class Cadastro {

    public static void cadastrar(String nome, int idade) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio ou nulo.");
        }
        if (idade < 0 || idade > 120) {
            throw new IllegalArgumentException("A idade deve estar entre 0 e 120 anos.");
        }

        System.out.println("Cadastro realizado: " + nome.trim() + ", " + idade + " anos.");
    }

    public static void main(String[] args) {
        testarCadastro("Marina", 25); // válido
        testarCadastro("", 30);       // nome vazio
        testarCadastro(null, 22);     // nome nulo
        testarCadastro("Carlos", 150);// idade fora do intervalo
    }

    private static void testarCadastro(String nome, int idade) {
        try {
            cadastrar(nome, idade);
        } catch (IllegalArgumentException e) {
            System.out.println("Falha no cadastro: " + e.getMessage());
        }
    }
}
