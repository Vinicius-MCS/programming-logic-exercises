package exercicios.aritmetica;

import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite, respectivamente, os valores da velocidade inicial (em m/s), da aceleração (em m/s2) e do tempo do percurso (em s): ");

        double velocidadeInicial = input.nextDouble();
        double aceleracao = input.nextDouble();
        double tempo = input.nextDouble();

        double velocidadeFinal = velocidadeInicial + aceleracao * tempo;

        System.out.println("A velocidade final é " + velocidadeFinal + "m/s");

        input.close();
    }
}
