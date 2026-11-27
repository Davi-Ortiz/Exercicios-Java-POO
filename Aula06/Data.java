public class Data {
    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {
        if (mes < 1 || mes > 12) {
            throw new IllegalArgumentException("Mes deve estar entre 1 e 12.");
        }
        if (dia < 1 || dia > 31) {
            throw new IllegalArgumentException("Dia deve estar entre 1 e 31.");
        }
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public Data(int dia, int mes) {
        this(dia, mes, 2026);
    }

    public Data() {
        this(1, 1, 2026);
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }

    public static void main(String[] args) {
        Data dataCompleta = new Data(27, 11, 2026);
        Data dataSemAno = new Data(15, 8);
        Data dataPadrao = new Data();

        System.out.println(dataCompleta);
        System.out.println(dataSemAno);
        System.out.println(dataPadrao);

        // Teste opcional: new Data(10, 13, 2026) lanca IllegalArgumentException.
    }
}
