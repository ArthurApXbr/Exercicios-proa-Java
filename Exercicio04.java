import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        float n1, n2, n3;

        System.out.println("Digite a primeira nota:");
        n1 = entrada.nextFloat();

        System.out.println("Digite a segunda nota:");
        n2 = entrada.nextFloat();

        System.out.println("Digite a terceira nota:");
        n3 = entrada.nextFloat();

        float media = (n1 * 2 + n2 * 3 + n3 * 5) / (2 + 3 + 5);

        System.out.println("A media ponderada é: " + media);

        entrada.close();
    }
}
