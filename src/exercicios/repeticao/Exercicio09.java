package exercicios.repeticao;

import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite um número positivo e menor que cem: ");
        int numberOfTerms = input.nextInt();

        while (numberOfTerms <= 0 || numberOfTerms >= 100){
            System.out.println("Valor inválido. Deve ser um valor positivo menor que cem. Digite novamente: ");
            numberOfTerms = input.nextInt();
        }

        int term = 2;
        int increase = 3;
        int accumulator = 0;

        for (int i = 1; i <= numberOfTerms; i++){
            accumulator += term;
            term += increase;
            increase += 2;
        }

        System.out.println(accumulator);
    }
}
