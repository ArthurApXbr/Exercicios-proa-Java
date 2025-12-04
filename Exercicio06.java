import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int a, b, temp;

        System.out.println("Digite o primeiro numero:");
        a = entrada.nextInt();

        System.out.println("Digite o segundo numero:");
        b = entrada.nextInt();

        temp = a;
        a = b;
        b = temp;

        System.out.println("Apos a troca:");
        System.out.println("Primeiro numero: " + a);
        System.out.println("Segundo numero: " + b);

        entrada.close();
    }
}
