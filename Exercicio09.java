import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int anos, meses, dias;

        System.out.println("Digite sua idade em anos:");
        anos = entrada.nextInt();

        System.out.println("Digite os meses:");
        meses = entrada.nextInt();

        System.out.println("Digite os dias:");
        dias = entrada.nextInt();

        int total = (anos * 365) + (meses * 30) + dias;

        System.out.println("Voce tem aproximadamente " + total + " dias de vida.");

        entrada.close();
    }
}
