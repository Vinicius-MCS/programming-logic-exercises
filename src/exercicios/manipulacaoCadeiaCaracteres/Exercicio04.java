package exercicios.manipulacaoCadeiaCaracteres;

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String frase = input.nextLine();

        int chaveCriptografia = input.nextInt();

        String fraseCriptografada = "";
        int codigoOriginal;
        int codigoNovo;
        char novaLetra;

        for(int i = 0; i < frase.length(); i++){
            if(Character.isLetter(frase.charAt(i))){
                codigoOriginal = (int) frase.charAt(i);
                codigoNovo = codigoOriginal + chaveCriptografia;
                novaLetra = (char) codigoNovo;
                fraseCriptografada += (char) novaLetra;
            } else{
                fraseCriptografada += frase.charAt(i);
            }
        }

        System.out.println(frase);
        System.out.println(chaveCriptografia);
        System.out.println(fraseCriptografada);
    }
}
