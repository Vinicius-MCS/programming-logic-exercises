package exercicios.repeticao;

import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = -1;

        while (number < 0){
            System.out.println("Write a number: ");
            number = input.nextInt();
        }

        for (int i = 1; i <= 10; i++){
            System.out.println(i + " X " + number + " = " + i * number);
        }

        input.close();
    }
}
