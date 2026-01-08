package exercicios.repeticao;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numeroInserido = -1;

        while (numeroInserido < 0){
            System.out.println("Digite um número: ");
            numeroInserido = input.nextInt();
        }

        System.out.println("Código encerrado");

        input.close();
    }
}
