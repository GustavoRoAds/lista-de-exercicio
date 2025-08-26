package exercicio6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        int numero = 4;

        System.out.println("Chute um numero de 0 a 10: ");
        int chute = leia.nextInt();

        if (chute == numero){
            System.out.println("Acertou!!! É o numero 4!");
        }else {
            System.out.println("Errou!! ");
        }
    }
}
