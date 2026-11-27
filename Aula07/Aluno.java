import java.util.Objects;

public class Aluno extends Pessoa {
    private String matricula;
    private String curso;

    public Aluno(String nome, int idade, String matricula, String curso) {
        super(nome, idade);
        this.matricula = matricula;
        this.curso = curso;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getCurso() {
        return curso;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", matrícula: " + matricula
                + ", curso: " + curso;
    }

    /*
     * Dois alunos são considerados iguais quando possuem a mesma matrícula.
     *
     * Experimento solicitado:
     * Comente a linha @Override abaixo e execute TesteEqualsAluno novamente.
     * O resultado de == e equals() continuará igual neste exemplo, pois o
     * método ainda sobrescreve equals(Object). O que muda é que o compilador
     * deixa de verificar se a assinatura realmente sobrescreve um método.
     */
    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Aluno)) {
            return false;
        }

        Aluno outro = (Aluno) objeto;
        return Objects.equals(this.matricula, outro.matricula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matricula);
    }
}
