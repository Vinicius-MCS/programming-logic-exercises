package exercicios.selecao;

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite as medidas da base e da altura do retângulo do terreno: ");

        double base = input.nextDouble();
        double altura = input.nextDouble();

        double area = base * altura;

        System.out.println(area > 100 ? "Terreno grande" : "");

        input.close();
    }
}
