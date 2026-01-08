package exercicios.selecao;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite dois números inteiros diferentes: ");

        int valor1 = input.nextInt();
        int valor2 = input.nextInt();

        System.out.println(valor1 < valor2 ? valor1 + " é o menor" : valor2 + " é o menor");

        input.close();
    }
}
