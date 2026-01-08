package exercicios.aritmetica;

import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite a nota do aluno da primeira prova: ");

        double notaPrimeiraProva = input.nextDouble();

        double notaSegundaProva = (15 - notaPrimeiraProva)/2;

        System.out.println("A nota que o aluno deve tirar na segunda prova é " + notaSegundaProva);

        input.close();
    }
}
