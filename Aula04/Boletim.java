import java.util.Scanner;

public class Boletim {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String[] nomes = new String[3];
        double[][] notas = new double[3][3];

        for (int aluno = 0; aluno < nomes.length; aluno++) {
            System.out.printf("%nAluno %d%n", aluno + 1);
            System.out.print("Nome: ");
            nomes[aluno] = entrada.nextLine();

            for (int nota = 0; nota < notas[aluno].length; nota++) {
                System.out.printf("Digite a %da nota: ", nota + 1);
                notas[aluno][nota] = entrada.nextDouble();
            }
            entrada.nextLine(); // Consome a quebra de linha antes do proximo nome.
        }

        System.out.println("\n================ BOLETIM ================");
        System.out.printf("%-20s %8s %8s %8s %8s%n",
                "ALUNO", "NOTA 1", "NOTA 2", "NOTA 3", "MEDIA");
        System.out.println("------------------------------------------");

        for (int aluno = 0; aluno < nomes.length; aluno++) {
            double soma = 0;
            for (int nota = 0; nota < notas[aluno].length; nota++) {
                soma += notas[aluno][nota];
            }
            double media = soma / notas[aluno].length;

            System.out.printf("%-20s %8.2f %8.2f %8.2f %8.2f%n",
                    nomes[aluno],
                    notas[aluno][0],
                    notas[aluno][1],
                    notas[aluno][2],
                    media);
        }

        entrada.close();
    }
}

/*
 * O mais chato nessa abordagem e manter os dados relacionados em arrays
 * separados e acessar cada nota usando os mesmos indices do array de nomes.
 * Isso exige cuidado para nao misturar as informacoes de alunos diferentes.
 */
