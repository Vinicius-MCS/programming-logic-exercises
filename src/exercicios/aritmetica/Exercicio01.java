package exercicios.aritmetica;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite a medida da aresta do quadrado: ");
        double aresta = entrada.nextDouble();

        double area = Math.pow(aresta, 2);

        System.out.println("A área é " + area);

        entrada.close();
    }
}
