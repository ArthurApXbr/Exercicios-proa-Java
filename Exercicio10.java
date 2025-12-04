import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double salario;

        System.out.println("Digite o salario do funcionario:");
        salario = entrada.nextDouble();

        double novo = salario + (salario * 0.15);

        System.out.println("O novo salario é: " + novo);

        entrada.close();
    }
}
