package exercicios.matrizes;

public class Exercicio10 {
    public static void main(String[] args) {
        String[] nomes = new String[]{"V", "P", "J"};
        char[] sexo = new char[]{'M', 'M', 'M'};
        int[] idades = new int[]{18, 23, 9};

        int menor = -1;

        int ultimoMenor;

        int posicaoMenor = 0;

        for (int i = 0; i < idades.length; i++){

            ultimoMenor = menor;

            for (int j = 0; j < idades.length; j++){
                if (idades[j] > menor){
                    menor = idades[j];
                }
            }

            for (int j = 0; j < idades.length; j++){
                if(idades[j] <= menor && idades[j] > ultimoMenor){
                    menor = idades[j];

                    posicaoMenor = j;
                }
            }

            System.out.println(nomes[posicaoMenor]);
            System.out.println(sexo[posicaoMenor]);
            System.out.println(idades[posicaoMenor]);
        }
    }
}
