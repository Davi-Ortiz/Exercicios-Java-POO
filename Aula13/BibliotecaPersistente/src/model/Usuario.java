package model;

public class Usuario {
    private int id;
    private String nome;
    private double multa;
    private boolean ativo;

    public Usuario(int id, String nome) { this(id, nome, 0.0, true); }

    public Usuario(int id, String nome, double multa, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.multa = multa;
        this.ativo = ativo;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getMulta() { return multa; }
    public boolean isAtivo() { return ativo; }
    public void setMulta(double multa) { this.multa = Math.max(0, multa); }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    @Override
    public String toString() {
        return id + " - " + nome + " | Multa: R$ " + String.format("%.2f", multa)
                + " | " + (ativo ? "Ativo" : "Suspenso");
    }
}
