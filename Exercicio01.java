import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int n1, n2;

        System.out.println("Digite o primeiro numero:");
        n1 = entrada.nextInt();

        System.out.println("Digite o segundo numero:");
        n2 = entrada.nextInt();

        System.out.println("Soma: " + (n1 + n2));
        System.out.println("Subtracao: " + (n1 - n2));
        System.out.println("Multiplicacao: " + (n1 * n2));
        System.out.println("Divisao: " + ((float)n1 / n2));

        entrada.close();
    }
}
