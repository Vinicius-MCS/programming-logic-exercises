package exercicios.repeticao;

public class Exercicio08 {
    public static void main(String[] args) {
        // 1, 1, 2, 3, 5, 8, 13, 21...

        int last = 1;
        int lastButOne = 0;
        int number;

        System.out.print(1);

        for (int i = 0; i <= 30; i++){
            number = last + lastButOne;
            System.out.print(", " + number);
            lastButOne = last;
            last = number;
        }
    }
}
