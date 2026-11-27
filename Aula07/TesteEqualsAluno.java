public class TesteEqualsAluno {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Carlos", 19, "2025100", "Java");
        Aluno aluno2 = new Aluno("Carlos Silva", 20, "2025100", "Sistemas");

        // == verifica se as referências apontam para o mesmo objeto.
        System.out.println("aluno1 == aluno2: " + (aluno1 == aluno2));

        // equals() foi sobrescrito para comparar a matrícula.
        System.out.println("aluno1.equals(aluno2): " + aluno1.equals(aluno2));

        Aluno[] alunos = {
            new Aluno("Julia", 21, "2025200", "Redes"),
            aluno1,
            new Aluno("Pedro", 23, "2025300", "Banco de Dados")
        };

        Aluno alunoProcurado = aluno2;
        boolean encontrado = false;

        for (Aluno aluno : alunos) {
            if (aluno.equals(alunoProcurado)) {
                encontrado = true;
                System.out.println("Aluno encontrado: " + aluno);
                break;
            }
        }

        System.out.println("Encontrado no vetor: " + encontrado);
    }
}
