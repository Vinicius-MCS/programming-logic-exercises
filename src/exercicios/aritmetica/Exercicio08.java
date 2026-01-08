package exercicios.aritmetica;

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite os valores dos cinco produtos e depois o valor em espécie entregue: ");

        double valor1 = input.nextDouble();
        double valor2 = input.nextDouble();
        double valor3 = input.nextDouble();
        double valor4 = input.nextDouble();
        double valor5 = input.nextDouble();
        double valorPago = input.nextDouble();

        double valorTroco = valorPago - (valor1 + valor2 + valor3 + valor4 + valor5);

        System.out.println("O valor do troco é R$" + valorTroco);

        input.close();
    }
}
