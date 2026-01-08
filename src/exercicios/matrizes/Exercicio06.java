package exercicios.matrizes;

import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int length = 3;

        String[] names = new String[length];

        char[] sex = new char[length];

        int[] ages = new int[length];

        for(int i = 0; i < length; i++){
            System.out.println("Digite o nome, o sexo (M/F) e a idade: ");

            names[i] = input.nextLine();

            do {
                sex[i] = input.nextLine().charAt(0);
            } while (sex[i] != 'M' && sex[i] != 'F');

            do {
                ages[i] = input.nextInt();
            } while (ages[i] < 0);

            input.nextLine();
        }

        int amount = 0;

        for(int i = 0; i < ages.length; i++){
            if (ages[i] > 18){
                System.out.println(names[i] + " - " + sex[i] + " - " + ages[i]);
                amount++;
            }
        }

        System.out.println(amount);
        System.out.println((float) amount/ length);
    }
}
