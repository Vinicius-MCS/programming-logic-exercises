package exercicios.selecao;

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o sexo (M / F), o peso e a altura da pessoa: ");

        char sexo = input.next().charAt(0);
        double peso = input.nextDouble();
        double altura = input.nextDouble();

        double r = peso / Math.pow(altura, 2);

        if (sexo == 'M'){
            if (r < 20){
                System.out.println("Abaixo do peso");
            } else if(r < 25){
                System.out.println("Peso ideal");
            }  else{
                System.out.println("Acima do peso");
            }
        } else{
            if (r < 19){
                System.out.println("Abaixo do peso");
            } else if(r < 24){
                System.out.println("Peso ideal");
            } else{
                System.out.println("Acima do peso");
            }
        }

        input.close();
    }
}
