public class Projetor implements Emprestavel {
    private String patrimonio;
    private boolean emprestado;

    public Projetor(String patrimonio) {
        this.patrimonio = patrimonio;
    }

    @Override
    public void emprestar(String responsavel) {
        if (emprestado) {
            System.out.println("Projetor " + patrimonio + " já está emprestado.");
            return;
        }
        emprestado = true;
        System.out.println("Projetor " + patrimonio + " emprestado para " + responsavel + ".");
    }

    @Override
    public void devolver() {
        emprestado = false;
        System.out.println("Projetor " + patrimonio + " devolvido.");
    }
}
