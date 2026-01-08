package exercicios.matrizes;

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[20];

        for (int i = 0; i < numbers.length; i++){
            numbers[i] = input.nextInt();
        }

        System.out.println("Digite a constante multiplicativa: ");
        int multiplicativeConst = input.nextInt();

        int[] equivalentNumbers = new int[numbers.length];

        for (int i = 0; i < numbers.length; i++){
            equivalentNumbers[i] = multiplicativeConst * numbers[i];
            System.out.println(equivalentNumbers[i]);
        }
    }
}
