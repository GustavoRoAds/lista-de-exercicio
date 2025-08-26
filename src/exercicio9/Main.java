package exercicio9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Informe o preço do Produto ");
        double prod = leia.nextDouble();

        double dif = 0.0;
        if (prod > 50){
            dif =  prod * 0.15;
            System.out.println("O preço do Produto com Desconto de 15% é: "+ (prod - dif));
        }else {
            System.out.println("O preço do Produto é: "+ prod);
        }
    }
}
