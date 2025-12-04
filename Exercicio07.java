import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double deposito, taxa;

        System.out.println("Digite o valor do deposito mensal:");
        deposito = entrada.nextDouble();

        System.out.println("Digite a taxa de juros mensal (em %):");
        taxa = entrada.nextDouble() / 100;

        double montante = 0;

        for (int i = 0; i < 12; i++) {
            montante = montante + deposito;
            montante = montante + (montante * taxa);
        }

        System.out.println("Montante apos 12 meses: " + montante);

        entrada.close();
    }
}
