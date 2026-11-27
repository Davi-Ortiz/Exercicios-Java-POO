public class Turma {
    public static void main(String[] args) {
        Aluno[] alunos = {
            new Aluno("Ana"),
            new Aluno("Bruno"),
            new Aluno("Carla")
        };

        System.out.println("Alunos matriculados: " + Aluno.getTotalMatriculados());

        alunos[0].setNota(0, 8.0);
        alunos[0].setNota(1, 7.5);
        alunos[0].setNota(2, 9.0);

        alunos[1].setNota(0, 5.0);
        alunos[1].setNota(1, 6.0);
        alunos[1].setNota(2, 4.5);

        alunos[2].setNota(0, 10.0);
        alunos[2].setNota(1, 9.0);
        alunos[2].setNota(2, 8.5);

        System.out.println("\n--- Boletim da turma ---");
        for (Aluno aluno : alunos) {
            System.out.println(aluno);
        }

        System.out.println("\nTotal final de matriculados: "
                + Aluno.getTotalMatriculados());

        // Exemplo de validacao: a linha abaixo provocaria IllegalArgumentException.
        // alunos[0].setNota(3, 11.0);
    }
}
