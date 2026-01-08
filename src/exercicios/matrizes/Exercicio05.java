package exercicios.matrizes;

import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[][] data = new String[3][3];

        for (int i = 0; i < data.length; i++){
            System.out.println("Digite o nome, o sexo (M/F) e a idade da pessoa: ");

            data[i][0] = input.nextLine();

            do {
                data[i][1] = input.nextLine();
            } while (data[i][1] != "M" && data[i][1] != "F");

            do {
                data[i][2] = input.nextLine();
            } while (Integer.parseInt(data[i][2]) <= 0);
        }

        for (int i = 0; i < data.length; i++){
            if(data[i][1] == "F"){
                System.out.println(data[i][0] + " - " + data[i][1] + " - " + data[i][2] + " anos");
            }
        }

        input.close();
    }
}
