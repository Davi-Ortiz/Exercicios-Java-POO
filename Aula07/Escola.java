public class Escola {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Ana", 20, "2025001", "Análise e Desenvolvimento de Sistemas");
        Aluno aluno2 = new Aluno("Bruno", 22, "2025002", "Ciência da Computação");
        Professor professor = new Professor("Mariana", 38, "Programação Java");

        System.out.println("=== Pessoas da escola ===");
        System.out.println(aluno1);
        System.out.println(aluno2);
        System.out.println(professor);
    }
}
