package exercicios.matrizes;

public class Exercicio07 {
    public static void main(String[] args) {
        int[] vetor = new int[]{8, 6, 2, 9, 11, 10, 0, 4};

        int ultimoMenor = -1;

        int menor = vetor[0];

        for(int i = 0; i < vetor.length; i++){

            for(int j = 0; j < vetor.length; j++){
                if(vetor[j] > menor){
                    menor = vetor[j];
                }
            }

            for(int j = 0; j < vetor.length; j++){
                if(vetor[j] < menor && vetor[j] > ultimoMenor){
                    menor = vetor[j];
                }
            }

            ultimoMenor = menor;

            System.out.println(menor);
        }
    }
}
