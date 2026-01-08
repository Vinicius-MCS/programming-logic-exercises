package exercicios.matrizes;

public class Exercicio08 {
    public static void main(String[] args) {
        int[] vetor = new int[]{8, 6, 2, 9, 11, 10, 0, 4};

        int maior = vetor[0];

        for (int j = 0; j < vetor.length; j++){
            if(vetor[j] > maior){
                maior = vetor[j];
            }
        }

        int ultimoMaior = maior + 1;

        for (int i = 0; i < vetor.length; i++){

            for (int j = 0; j < vetor.length; j++){
                if(vetor[j] < maior){
                    maior = vetor[j];
                }
            }

            for (int j = 0; j < vetor.length; j++){
                if(vetor[j] > maior && vetor[j] < ultimoMaior){
                    maior = vetor[j];
                }
            }

            ultimoMaior = maior;

            System.out.println(maior);
        }
    }
}
