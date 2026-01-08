package exercicios.matrizes;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[20];

        for (int i = 0; i < numbers.length; i++){
            numbers[i] = input.nextInt();
        }

        System.out.println("Digite a constante multiplicativa: ");
        int multiplicativeConst = input.nextInt();

        for (int num: numbers){
            num *= multiplicativeConst;
            System.out.println(num);
        }
    }
}
