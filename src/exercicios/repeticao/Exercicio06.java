package exercicios.repeticao;

import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite um número positivo: ");
        int number = input.nextInt();

        while(number < 0){
            System.out.println("Digite outro número:");
            number = input.nextInt();
        }

        System.out.println("Digite dois números, considerando o segundo deve ser maior que o primeiro: ");
        int firstNumber = input.nextInt();
        int secondNumber = input.nextInt();

        while(firstNumber > secondNumber){
            System.out.println("Digite um valor maior para o segundo número: ");
            secondNumber = input.nextInt();
        }

        for(int i = secondNumber; i >= firstNumber; i--){
            System.out.println(i + " X " + number + " = " + i * number);
        }
    }
}
