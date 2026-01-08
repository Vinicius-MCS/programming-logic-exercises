package exercicios.repeticao;

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a positive number less than twenty: ");
        int numberOfTerms = input.nextInt();

        while(numberOfTerms < 0 || numberOfTerms >= 20){
            System.out.println("The number is not within the range. Enter again: ");
            numberOfTerms = input.nextInt();
        }

        int higherValue = 0;
        int lowestValue = 0;
        int sum = 0;
        int positiveNumbers = 0;
        int negativeNumbers = 0;

        for (int i = 1; i <= numberOfTerms; i++){

            System.out.println("Enter a random number: ");
            int term = input.nextInt();

            if (term >= 0){
                positiveNumbers++;
            } else if(term < 0){
                negativeNumbers--;
            }

            if (term > higherValue){
                higherValue = term;
            } else if (term < lowestValue) {
                lowestValue = term;
            }

            sum += term;

        }

        double mean = sum / numberOfTerms;
        double percentageOfNegValues = 100 * negativeNumbers / numberOfTerms;
        double percentageOfPositValues = 100 * positiveNumbers / numberOfTerms;

        System.out.println(higherValue);
        System.out.println(lowestValue);
        System.out.println(sum);
        System.out.println(mean);
        System.out.println(percentageOfPositValues);
        System.out.println(percentageOfNegValues);
    }
}
