package exercicios.aritmetica;

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite os quatro valores para o cálculo da média: ");

        double valor1 = input.nextDouble();
        double valor2 = input.nextDouble();
        double valor3 = input.nextDouble();
        double valor4 = input.nextDouble();

        double media = (valor1 + valor2 + valor3 + valor4)/4;

        System.out.println("A média é " + media);

        input.close();
    }
}
