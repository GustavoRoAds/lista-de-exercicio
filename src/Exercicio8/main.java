package Exercicio8;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Informe o Salario atual: ");
        double salarioA = leia.nextDouble();

        double dif = 0.0;
        if (salarioA < 1000){
            dif =  salarioA * 0.1;
            System.out.println("Seu Salario com aumento de 10% vai ser: "+ (salarioA + dif));
        }else {
            dif = salarioA * 0.05;
            System.out.println("Seu Salario com aumento de 5% vai ser: "+ (salarioA + dif));
        }

//        System.out.println("Seu Salario atual vai ser: "+ (salarioA + dif));
    }

}
