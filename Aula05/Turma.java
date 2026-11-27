import java.util.Scanner;

public class Turma {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Aluno[] alunos = new Aluno[3];

        for (int i = 0; i < alunos.length; i++) {
            System.out.printf("%nAluno %d%n", i + 1);
            System.out.print("Nome: ");
            String nome = entrada.nextLine();

            System.out.print("Primeira nota: ");
            double nota1 = entrada.nextDouble();
            System.out.print("Segunda nota: ");
            double nota2 = entrada.nextDouble();
            System.out.print("Terceira nota: ");
            double nota3 = entrada.nextDouble();
            entrada.nextLine();

            alunos[i] = new Aluno(nome, nota1, nota2, nota3);
        }

        System.out.println("\n================ BOLETIM ================");
        System.out.printf("%-20s %8s %8s %8s %8s%n",
                "ALUNO", "NOTA 1", "NOTA 2", "NOTA 3", "MEDIA");
        System.out.println("------------------------------------------");

        for (Aluno aluno : alunos) {
            System.out.printf("%-20s %8.2f %8.2f %8.2f %8.2f%n",
                    aluno.getNome(),
                    aluno.getNota(0),
                    aluno.getNota(1),
                    aluno.getNota(2),
                    aluno.calcularMedia());
        }

        entrada.close();
    }
}

/*
 * Comparacao de linhas:
 * Aula 04 - Boletim.java: 50 linhas (versao com arrays paralelos).
 * Aula 05 - Aluno.java: 25 linhas; Turma.java: 50 linhas; total: 75 linhas.
 *
 * Na versao com a classe Aluno, ficou mais facil manter os dados de cada
 * estudante juntos. Alterar ou acrescentar informacoes do aluno fica mais
 * organizado, sem depender de indices correspondentes em arrays separados.
 */
