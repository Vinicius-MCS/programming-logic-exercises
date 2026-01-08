package exercicios.selecao;

import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite a aceleração, a velocidade inicial e o tempo de percurso do veículo: ");

        double aceleracao = input.nextDouble();
        double velocidadeInicial = input.nextDouble();
        double tempoPercurso = input.nextDouble();

        double velocidadeFinal = (velocidadeInicial + aceleracao * tempoPercurso) * 3.6;

        if (velocidadeFinal <= 40){
            System.out.println("Veículo muito lento");
        } else if(velocidadeFinal <= 60){
            System.out.println("Velocidade permitida");
        } else if(velocidadeFinal <= 80){
            System.out.println("Velocidade de cruzeiro");
        } else if(velocidadeFinal <= 120){
            System.out.println("Veículo rápido");
        } else{
            System.out.println("Veículo muito rápido");
        }
    }
}
