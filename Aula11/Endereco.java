public record Endereco(String logradouro, String cidade, String estado, String cep) {
    public Endereco {
        if (logradouro == null || logradouro.isBlank()) {
            throw new IllegalArgumentException("Logradouro é obrigatório.");
        }
        if (cidade == null || cidade.isBlank()) {
            throw new IllegalArgumentException("Cidade é obrigatória.");
        }
        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException("Estado é obrigatório.");
        }
        if (cep == null || !cep.matches("\\d{5}-?\\d{3}")) {
            throw new IllegalArgumentException("CEP inválido. Use 00000-000.");
        }

        logradouro = logradouro.trim();
        cidade = cidade.trim();
        estado = estado.trim();
    }
}
