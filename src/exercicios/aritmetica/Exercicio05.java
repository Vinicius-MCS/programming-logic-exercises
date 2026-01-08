package exercicios.aritmetica;

import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite a temperatura em graus Celsius: ");

        double tempCelsius = input.nextDouble();

        double tempFahrenheit = 1.8*tempCelsius + 32;

        System.out.println("A temperatura em graus Fahrenheit é " + tempFahrenheit);

        input.close();
    }
}
