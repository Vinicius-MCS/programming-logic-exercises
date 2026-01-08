package exercicios.repeticao;

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char sex = 'A';

        System.out.println("Write your sex: ");

        while(sex != 'M' && sex != 'F'){
            sex = input.next().charAt(0);
        }

        input.close();
    }
}
