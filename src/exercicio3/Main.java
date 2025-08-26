package exercicio3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);


        System.out.print("Digite um número inteiro: ");
        int x = leia.nextInt();

        System.out.println("\nValor inicial: " + x);

        int x1 = x;
        x1 += 3;
        System.out.println("Após x += 3: " + x1);

        int x2 = x;
        x2 *= 3;
        System.out.println("Após x *= 3: " + x2);

        int x3 = x;
        x3 -= 3;
        System.out.println("Após x -= 3: " + x3);

        leia.close();
    }
}
