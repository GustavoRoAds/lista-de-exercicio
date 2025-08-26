package exercicio1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Qual é o seu Nome? ");
        String nome = leia.nextLine();

        System.out.println("Olá " + nome + ", seja bem-vindo ao sistema!");
    }
}
