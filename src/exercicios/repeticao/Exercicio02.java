package exercicios.repeticao;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite dois valores: ");

        int primeiroValor = input.nextInt();
        int segundoValor = input.nextInt();

        while (primeiroValor >= segundoValor){
            System.out.println("Digite novamente o segundo valor: ");
            segundoValor = input.nextInt();
        }

        input.close();
    }
}
