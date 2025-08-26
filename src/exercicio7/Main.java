package exercicio7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Infome seu Nome: ");
        String nome = leia.nextLine();

        System.out.println("Infome seu Sobrenome: ");
        String sobrenome = leia.nextLine();

        System.out.println("Infome sua Função: ");
        String funcao = leia.nextLine();

        System.out.println("Infome seu Salario: ");
        double salario = leia.nextInt();

        System.out.println("Infome um valor de gratificação: ");
        double gratif = leia.nextInt();

        System.out.println("Informe o Desconto: ");
        double desconto = leia.nextInt();

        System.out.println("----------RELATORIO----------");
        System.out.println("Nome Completo: " + nome + sobrenome);
        System.out.println("Função: "+ funcao);
        System.out.println("Salario: "+ salario);
        System.out.println("Gratificação: "+ gratif);
        System.out.println("Desconto: "+ desconto);

        double salariofinal = (salario - desconto) + gratif;
        System.out.println("Salario Final: "+ salariofinal);
    }
}
