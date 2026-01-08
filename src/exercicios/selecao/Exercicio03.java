package exercicios.selecao;

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite dois números inteiros: ");

        int valor1 = input.nextInt();
        int valor2 = input.nextInt();

        if (valor1 > valor2){
            System.out.println(valor1 + " é o maior");
        } else if(valor1 == valor2){
            System.out.println("Os valores são iguais");
        } else{
            System.out.println(valor2 + " é o maior");
        }

        input.close();
    }
}
