import java.util.ArrayList;
import java.util.List;

public class Turma {
    private final List<Aluno> alunos = new ArrayList<>();

    public void matricular(Aluno aluno) {
        if (aluno == null) {
            System.out.println("Não é possível matricular um aluno nulo.");
            return;
        }
        if (buscarPorMatricula(aluno.getMatricula()) != null) {
            System.out.println("Já existe um aluno com essa matrícula.");
            return;
        }
        alunos.add(aluno);
    }

    public Aluno buscarPorMatricula(String matricula) {
        for (Aluno aluno : alunos) {
            if (aluno.getMatricula().equalsIgnoreCase(matricula)) {
                return aluno;
            }
        }
        return null;
    }

    public boolean remover(String matricula) {
        Aluno aluno = buscarPorMatricula(matricula);
        if (aluno == null) {
            return false;
        }
        alunos.remove(aluno);
        return true;
    }

    public List<Aluno> listarAprovados() {
        List<Aluno> aprovados = new ArrayList<>();
        for (Aluno aluno : alunos) {
            if (aluno.getNota() >= 7.0) {
                aprovados.add(aluno);
            }
        }
        return aprovados;
    }

    public double calcularMediaDaTurma() {
        if (alunos.isEmpty()) {
            return 0.0;
        }
        double soma = 0.0;
        for (Aluno aluno : alunos) {
            soma += aluno.getNota();
        }
        return soma / alunos.size();
    }
}
