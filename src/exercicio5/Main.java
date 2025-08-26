package exercicio5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("informe um Numero: ");
        int a = leia.nextInt();

        System.out.println("informe um Numero: ");
        int b = leia.nextInt();

        System.out.println("informe um Numero: ");
        int c = leia.nextInt();

//        int X= 4A + 5B – 3C + AB + AC – BC/2
        int x = 4 * a + 5 * b - 3 * c + (a * b) + (a * c) - (b * c) / 2;

        System.out.println("resposta: "+ x);
    }

}
