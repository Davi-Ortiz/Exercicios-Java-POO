public class Musica extends Midia implements Baixavel {
    private double tamanhoMb;

    public Musica(String titulo, int duracaoMinutos, double tamanhoMb) {
        super(titulo, duracaoMinutos);
        this.tamanhoMb = tamanhoMb;
    }

    @Override
    public void reproduzir() {
        System.out.println("Tocando música: " + getTitulo()
                + " (" + getDuracaoMinutos() + " min)");
    }

    @Override
    public void baixar() {
        System.out.println("Baixando música: " + getTitulo());
    }

    @Override
    public double getTamanhoMb() {
        return tamanhoMb;
    }
}
