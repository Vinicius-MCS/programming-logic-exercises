package exercicios.manipulacaoCadeiaCaracteres;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String frase = input.nextLine();

        System.out.println(frase);

        int quantFrases = 1;

        for(int i = frase.length(); i > 0; i--){
            System.out.print(frase.charAt(i-1));
        }

        for(int i = 0; i < frase.length(); i++){
            if(frase.charAt(i) == ' '){
                quantFrases++;
            }
        }

        System.out.println();
        System.out.println(quantFrases);
    }
}
