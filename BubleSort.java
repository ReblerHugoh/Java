public class BubleSort {
    public static void main(String[] args) {
        int[] numeros = {5,3,8,4,2};
        //Exibindo o vetor antes da ordenação
        System.out.println("Antes da Ordenação: ");
        visualizaVetor(numeros);

        BubbleSort(numeros);

        //Exibindo o vetor depois da ordenação
        System.out.println("\nDepois da Ordenação: ");
        visualizaVetor(numeros);
    }

    public static void visualizaVetor(int vetor[]){
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + " || ");
        }
        System.out.println();
    }

    public static void BubbleSort(int[] numeros){
        //Buble Sort
        for (int i = 0; i < numeros.length -1; i++) {
            for (int j = 0; j < numeros.length - 1; j++) {
                System.out.println("\nInteração " + i + " : " + j);
                //compara elementos vizinhos
                if (numeros[j] > numeros[j + 1]) {
                    //troca os valores
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
                visualizaVetor(numeros);
            }
        }
    }
}
