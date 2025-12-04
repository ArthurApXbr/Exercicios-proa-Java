import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double raio;

        System.out.println("Digite o raio do circulo:");
        raio = entrada.nextDouble();

        double area = Math.PI * raio * raio;
        double perimetro = 2 * Math.PI * raio;

        System.out.println("area: " + area);
        System.out.println("perimetro: " + perimetro);

        entrada.close();
    }
}
