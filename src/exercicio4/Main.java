package exercicio4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Informe a Base: ");
        double base = leia.nextDouble();

        System.out.println("Informe a Altura: ");
        double altura = leia.nextDouble();

        double calc = base * altura;
        double perimetro = 2 * (base + altura);

        System.out.printf("\nÁrea do retângulo: " + calc);
        System.out.println("Perímetro do retângulo: "+ perimetro);
    }
}
