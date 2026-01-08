package exercicios.matrizes;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numberSequence = new int[10];


        for (int i = 0; i < numberSequence.length; i++){
            numberSequence[i] = input.nextInt();
        }

        int[] reverseNumberSequence = new int[numberSequence.length];

        int j = 0;

        for (int i = numberSequence.length - 1; i >= 0; i--) {
            reverseNumberSequence[j] = numberSequence[i];

            j++;
        }

        for (int num: reverseNumberSequence){
            System.out.println(num);
        }
    }
}
