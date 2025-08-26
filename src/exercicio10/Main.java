package exercicio10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.print("Digite a massa do objeto (kg): ");
        double m = leia.nextDouble();

        System.out.print("Digite a velocidade do objeto (m/s): ");
        double v = leia.nextDouble();

        double Ec = (m * Math.pow(v, 2)) / 2;
        System.out.println("Energia Cinética (Ec): " + Ec + " J");

        double g = 9.8;
        double h = Ec / (m * g);
        System.out.println("Altura correspondente (h): " + h + " m");
    }
}
