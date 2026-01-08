package exercicios.aritmetica;

import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite a cotação do dólar e a quantidade de dólares a ser convertida: ");

        double cotacaoDolar = input.nextDouble();

        double quantDolares = input.nextDouble();

        double quantReais = cotacaoDolar * quantDolares;

        System.out.println("U$" + quantDolares + " equivale a R$" + quantReais);

        input.close();
    }
}
