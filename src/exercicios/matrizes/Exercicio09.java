package exercicios.matrizes;

import java.util.Arrays;

public class Exercicio09 {
    public static void main(String[] args) {
        String[] nomes = new String[]{"V", "J", "P", "M", "C"};

        Arrays.sort(nomes);

        for(String nome: nomes){
            System.out.println(nome);
        }
    }
}
