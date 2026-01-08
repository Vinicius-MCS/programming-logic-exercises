package exercicios.selecao;

import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite três valores inteiros distintos: ");

        int valor1 = input.nextInt();
        int valor2 = input.nextInt();
        int valor3 = input.nextInt();

        if (valor1 > valor2 && valor1 > valor3){
            System.out.println(valor1 + " é o maior");
        } else if(valor2 > valor1 && valor2 > valor3){
            System.out.println(valor2 + " é o maior");
        } else{
            System.out.println(valor3 + " é o maior");
        }

        input.close();
    }
}
