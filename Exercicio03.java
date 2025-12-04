import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double base, altura;

        System.out.println("Digite a base do triangulo:");
        base = entrada.nextDouble();

        System.out.println("Digite a altura do triangulo:");
        altura = entrada.nextDouble();

        double area = (base * altura) / 2;

        System.out.println("A area do triangulo é: " + area);

        entrada.close();
    }
}
