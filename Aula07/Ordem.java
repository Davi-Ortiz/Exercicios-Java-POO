// Demonstra a ordem de execução dos construtores em uma hierarquia.
class Avo {
    public Avo() {
        System.out.println("Construtor da avó");
    }
}

class Mae extends Avo {
    public Mae() {
        System.out.println("Construtor da mãe");
    }
}

class Filha extends Mae {
    public Filha() {
        System.out.println("Construtor da filha");
    }
}

public class Ordem {
    public static void main(String[] args) {
        new Filha();
    }
}

/*
 * Ordem impressa:
 * 1. Construtor da avó
 * 2. Construtor da mãe
 * 3. Construtor da filha
 *
 * Isso acontece porque, ao construir uma Filha, o Java executa primeiro
 * o construtor da superclasse (Mae); antes dele, executa o da superclasse
 * de Mae (Avo). Só depois que toda a cadeia de superclasses termina é que
 * o corpo do construtor da classe Filha é executado.
 */
