public class Contato {
    private String nome;
    private String telefone;
    private String email;

    public Contato(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public String getEmail() { return email; }

    public String toCsv() {
        return limpar(nome) + ";" + limpar(telefone) + ";" + limpar(email);
    }

    public static Contato fromCsv(String linha) {
        String[] campos = linha.split(";", -1);
        if (campos.length != 3) throw new IllegalArgumentException("Esperados 3 campos.");
        return new Contato(campos[0].trim(), campos[1].trim(), campos[2].trim());
    }

    private static String limpar(String valor) {
        return valor == null ? "" : valor.replace(";", ",").replace("\n", " ").trim();
    }

    @Override
    public String toString() {
        return nome + " | " + telefone + " | " + email;
    }
}
