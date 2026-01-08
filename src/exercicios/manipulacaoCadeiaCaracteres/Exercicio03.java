package exercicios.manipulacaoCadeiaCaracteres;

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String frase = input.nextLine();

        String novaFrase = "";

        System.out.println(frase);

        int quantMaiusculas = 0;
        int quantMinusculas = 0;

        for(int i = 0; i < frase.length(); i++){
            if(Character.isUpperCase(frase.charAt(i))){
                quantMaiusculas++;
                novaFrase += Character.toLowerCase(frase.charAt(i));
            } else{
                quantMinusculas++;
                novaFrase += Character.toUpperCase(frase.charAt(i));
            }
        }

        System.out.println(quantMaiusculas);
        System.out.println(quantMinusculas);
        System.out.println(novaFrase);
    }
}
