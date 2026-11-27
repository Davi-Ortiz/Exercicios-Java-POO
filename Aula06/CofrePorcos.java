public class CofrePorcos {
    private int totalCentavos;
    private int moedas5;
    private int moedas10;
    private int moedas25;
    private int moedas50;
    private int moedas100;

    public void adicionarMoeda(int valorCentavos) {
        switch (valorCentavos) {
            case 5:
                moedas5++;
                break;
            case 10:
                moedas10++;
                break;
            case 25:
                moedas25++;
                break;
            case 50:
                moedas50++;
                break;
            case 100:
                moedas100++;
                break;
            default:
                System.out.println("Moeda rejeitada: valor nao aceito.");
                return;
        }

        totalCentavos += valorCentavos;
        System.out.printf("Moeda de %d centavo(s) adicionada.%n", valorCentavos);
    }

    public double getTotal() {
        return totalCentavos / 100.0;
    }

    public int getQuantidadeMoedas5() {
        return moedas5;
    }

    public int getQuantidadeMoedas10() {
        return moedas10;
    }

    public int getQuantidadeMoedas25() {
        return moedas25;
    }

    public int getQuantidadeMoedas50() {
        return moedas50;
    }

    public int getQuantidadeMoedas100() {
        return moedas100;
    }

    public double quebrar() {
        if (totalCentavos <= 2000) {
            System.out.println("Nao e possivel quebrar: o total precisa passar de R$ 20,00.");
            return 0.0;
        }

        double valorDevolvido = totalCentavos / 100.0;

        totalCentavos = 0;
        moedas5 = 0;
        moedas10 = 0;
        moedas25 = 0;
        moedas50 = 0;
        moedas100 = 0;

        return valorDevolvido;
    }

    public static void main(String[] args) {
        CofrePorcos cofre = new CofrePorcos();

        cofre.adicionarMoeda(5);
        cofre.adicionarMoeda(10);
        cofre.adicionarMoeda(25);
        cofre.adicionarMoeda(50);
        cofre.adicionarMoeda(100);
        cofre.adicionarMoeda(20); // Valor rejeitado.

        System.out.printf("%nTotal atual: R$ %.2f%n", cofre.getTotal());
        System.out.println("Moedas de 5 centavos: " + cofre.getQuantidadeMoedas5());
        System.out.println("Moedas de 10 centavos: " + cofre.getQuantidadeMoedas10());
        System.out.println("Moedas de 25 centavos: " + cofre.getQuantidadeMoedas25());
        System.out.println("Moedas de 50 centavos: " + cofre.getQuantidadeMoedas50());
        System.out.println("Moedas de 1 real: " + cofre.getQuantidadeMoedas100());

        cofre.quebrar(); // Nao quebra porque ainda nao passou de R$ 20,00.

        // Adiciona 20 moedas de R$ 1,00 para ultrapassar o limite.
        for (int i = 0; i < 20; i++) {
            cofre.adicionarMoeda(100);
        }

        double valorRetirado = cofre.quebrar();
        System.out.printf("%nValor devolvido ao quebrar: R$ %.2f%n", valorRetirado);
        System.out.printf("Total depois de quebrar: R$ %.2f%n", cofre.getTotal());
    }
}
