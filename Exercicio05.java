import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double base;

        System.out.println("Digite o salario base:");
        base = entrada.nextDouble();

        double liquido = base + (base * 0.05);

        System.out.println("Salario liquido: " + liquido);

        entrada.close();
    }
}
