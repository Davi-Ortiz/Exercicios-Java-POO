public class Podcast extends Midia {
    public Podcast(String titulo, int duracaoMinutos) {
        super(titulo, duracaoMinutos);
    }

    @Override
    public void reproduzir() {
        System.out.println("Reproduzindo podcast: " + getTitulo()
                + " (" + getDuracaoMinutos() + " min)");
    }
}
