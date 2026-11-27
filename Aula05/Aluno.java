public class Aluno {
    private String nome;
    private double[] notas;

    public Aluno(String nome, double nota1, double nota2, double nota3) {
        this.nome = nome;
        this.notas = new double[] {nota1, nota2, nota3};
    }

    public String getNome() {
        return nome;
    }

    public double getNota(int indice) {
        return notas[indice];
    }

    public double calcularMedia() {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }
}
