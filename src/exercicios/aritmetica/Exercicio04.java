package exercicios.aritmetica;

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite a distância em milhas: ");

        double distMilhas = input.nextDouble();

        double distKilometros = distMilhas * 1.852;

        System.out.println("A distância em Kilômetros é " + distKilometros);

        input.close();
    }
}
