package exercicios.manipulacaoCadeiaCaracteres;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String frase = input.nextLine();

        System.out.println(frase);

        int contador = 0;

        for(int i = 0; i < frase.length(); i++){
            if(frase.charAt(i) != ' '){
                contador++;
            }
        }

        System.out.println(contador);
    }
}
