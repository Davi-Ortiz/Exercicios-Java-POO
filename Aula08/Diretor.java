/*
 * Experimento do enunciado:
 *
 * Se esta classe fosse declarada como:
 *
 * public class Diretor extends Funcionario {
 *     public Diretor(String nome, String matricula, double salarioBase) {
 *         super(nome, matricula, salarioBase);
 *     }
 * }
 *
 * o compilador apresentaria um erro semelhante a:
 * Diretor is not abstract and does not override abstract method
 * calcularSalario() in Funcionario
 *
 * A classe abaixo é abstrata para que o projeto inteiro continue compilando.
 * Ela herda calcularSalario() sem implementá-lo e, por isso, não pode ser
 * instanciada. Uma classe concreta que estende Diretor deverá implementar
 * esse método.
 */
public abstract class Diretor extends Funcionario {
    public Diretor(String nome, String matricula, double salarioBase) {
        super(nome, matricula, salarioBase);
    }
}
