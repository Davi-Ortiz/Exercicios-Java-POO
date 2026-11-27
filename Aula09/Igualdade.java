import java.util.ArrayList;
import java.util.List;

public class Igualdade {
    public static void main(String[] args) {
        /*
         * ANTES de sobrescrever equals() e hashCode() em Aluno:
         * List<Aluno> listaAntes = new ArrayList<>();
         * listaAntes.add(new Aluno("2024001", "Ana", 8.0));
         * boolean resultadoAntes =
         *         listaAntes.contains(new Aluno("2024001", "Ana Souza", 9.0));
         * Resultado esperado: false, pois os objetos seriam comparados por referência.
         */

        // DEPOIS de sobrescrever equals() e hashCode() em Aluno:
        List<Aluno> alunos = new ArrayList<>();
        alunos.add(new Aluno("2024001", "Ana", 8.0));

        Aluno alunoIgual = new Aluno("2024001", "Ana Souza", 9.0);
        boolean resultadoDepois = alunos.contains(alunoIgual);

        // Resultado antes: false.
        // Resultado depois: true, pois equals() considera a matrícula.
        System.out.println("contains() depois de equals/hashCode: " + resultadoDepois);
    }
}
