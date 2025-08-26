package exercicio2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);


        System.out.println("Informe um numero: ");
        int num = leia.nextInt();

        System.out.println("Informe um numero: ");
        int num2 = leia.nextInt();

        System.out.println("Informe um numero: ");
        int num3 = leia.nextInt();

        int calc = num + num2 +num3;

        System.out.println("A soma dos numeros informados é: "+ calc);
    }
}
