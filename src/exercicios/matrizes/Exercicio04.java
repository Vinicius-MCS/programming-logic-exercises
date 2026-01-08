package exercicios.matrizes;

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numberOfTerms = -1;

        while (numberOfTerms <= 0 || numberOfTerms > 20){
            System.out.println("Digite a quantidade de valores do vetor, no intervalo de 1 a 20: ");
            numberOfTerms = input.nextInt();
        }

        int[] terms = new int[numberOfTerms];

        for (int i = 0; i < terms.length; i++){
            System.out.println("Digite o valor da posição " + i + " do vetor de números: ");
            terms[i] = input.nextInt();
        }

        boolean repeat = true;

        while (repeat == true){
            int i = 0;

            System.out.println("Digite o valor do termo a ser buscado: ");
            int termToSearch = input.nextInt();

            while (terms[i] != termToSearch && i < terms.length - 1){
                i++;
            }

            if (terms[i] == termToSearch){
                System.out.println("A posição do termo é " + i);
            } else{
                System.out.println("Valor não encontrado! Dseja fazer uma nova consulta? (S/N) ");
                if (input.next().charAt(0) == 'N'){
                    repeat = false;
                }
            }
        }

        System.out.println("Programa encerrado");
    }
}
