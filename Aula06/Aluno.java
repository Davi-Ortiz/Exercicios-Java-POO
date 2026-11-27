public class Aluno {
    private String nome;
    private double[] notas;
    private static int totalMatriculados = 0;

    public Aluno(String nome) {
        this.nome = nome;
        this.notas = new double[3];
        totalMatriculados++;
    }

    public void setNota(int indice, double nota) {
        if (indice < 0 || indice >= notas.length) {
            throw new IndexOutOfBoundsException("Indice de nota invalido.");
        }
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("A nota deve estar entre 0 e 10.");
        }
        notas[indice] = nota;
    }

    public double calcularMedia() {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }

    public static int getTotalMatriculados() {
        return totalMatriculados;
    }

    @Override
    public String toString() {
        double media = calcularMedia();
        String situacao = media >= 6.0 ? "Aprovado" : "Reprovado";
        return String.format("Aluno: %s | Media: %.2f | Situacao: %s",
                nome, media, situacao);
    }
}
