package exercicios.selecao;

import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o peso e a altura da pessoa: ");

        double peso = input.nextDouble();
        double altura = input.nextDouble();

        double r = peso / Math.pow(altura, 2);

        if (r < 20){
            System.out.println("Abaixo do peso ideal");
        } else if(r < 25){
            System.out.println("Peso ideal");
        } else {
            System.out.println("Acima do peso");
        }

        input.close();
    }
}
