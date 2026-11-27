public class Video extends Midia implements Baixavel {
    private double tamanhoMb;

    public Video(String titulo, int duracaoMinutos, double tamanhoMb) {
        super(titulo, duracaoMinutos);
        this.tamanhoMb = tamanhoMb;
    }

    @Override
    public void reproduzir() {
        System.out.println("Reproduzindo vídeo: " + getTitulo()
                + " (" + getDuracaoMinutos() + " min)");
    }

    @Override
    public void baixar() {
        System.out.println("Baixando vídeo: " + getTitulo());
    }

    @Override
    public double getTamanhoMb() {
        return tamanhoMb;
    }
}
