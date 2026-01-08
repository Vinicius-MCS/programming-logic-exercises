package exercicios.manipulacaoCadeiaCaracteres;

import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String fraseLida = input.nextLine();

        String palavraParaSerSubstituida = input.nextLine();

        String palavraParaSubstituir = input.nextLine();

        String palavraEncontrada = "";

        boolean isPalavraBuscada = false;

        String novaFraseSemSubstituicao = "";

        int contadorLetras = 0;

        int posicao = 0;

        String novaFraseComSubstituicao = "";

        for(int i = 0; i < fraseLida.length(); i++){
            if(contadorLetras == palavraParaSerSubstituida.length()){
                isPalavraBuscada = false;
            }

            if(fraseLida.charAt(i) == palavraParaSerSubstituida.charAt(0)){
                for(int j = i; j < i + palavraParaSerSubstituida.length(); j++){
                    palavraEncontrada += fraseLida.charAt(j);
                }

                if (palavraEncontrada.equals(palavraParaSerSubstituida)){
                    isPalavraBuscada = true;
                }
            }

            if(isPalavraBuscada){
                novaFraseSemSubstituicao += Character.toUpperCase(fraseLida.charAt(i));

                if(posicao < palavraParaSubstituir.length()){
                    novaFraseComSubstituicao += Character.toUpperCase(palavraParaSubstituir.charAt(posicao));
                    posicao++;
                }

            } else{
                novaFraseSemSubstituicao += Character.toLowerCase(fraseLida.charAt(i));
                novaFraseComSubstituicao += Character.toLowerCase(fraseLida.charAt(i));
                posicao = 0;
            }

            if(isPalavraBuscada){
                contadorLetras++;
            }
        }

        if(novaFraseSemSubstituicao == fraseLida){
            System.out.println("Nenhuma ocorrência encontrada");
        } else{
            System.out.println(novaFraseSemSubstituicao);
            System.out.println(novaFraseComSubstituicao);
        }
    }
}
