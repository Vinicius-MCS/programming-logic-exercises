package exercicios.manipulacaoCadeiaCaracteres;

import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String frase = input.nextLine();

        String palavraParaBuscar = input.nextLine();

        String palavraEncontrada = "";

        String novaFrase = "";

        boolean isPalavraBuscada = false;

        int contadorLetras = 0;

        for (int i = 0; i < frase.length(); i++){
            if(contadorLetras == palavraParaBuscar.length()){
                isPalavraBuscada = false;
            }

            if(frase.charAt(i) == palavraParaBuscar.charAt(0)){
                for(int j = i; j < i + palavraParaBuscar.length(); j++){
                    palavraEncontrada += frase.charAt(j);
                }
                if (palavraEncontrada.equals(palavraParaBuscar)){
                    isPalavraBuscada = true;
                }
            }

            if(isPalavraBuscada){
                novaFrase += Character.toUpperCase(frase.charAt(i));
            } else{
                novaFrase += frase.charAt(i);
            }

            if(isPalavraBuscada){
                contadorLetras++;
            }
        }

        if(novaFrase == frase){
            System.out.println("Nenhuma ocorrência encontrada");
        } else{
            System.out.println(novaFrase);
        }
    }
}
