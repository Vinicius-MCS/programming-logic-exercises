package exercicios.aritmetica;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o valor do diâmetro da esfera: ");
        double diametro = entrada.nextDouble();

        double raio = diametro / 2;

        double volume = 4.0/3 * 3.14 * Math.pow(raio, 3);

        System.out.println("O volume da esfera é " + volume);

        entrada.close();
    }
}
