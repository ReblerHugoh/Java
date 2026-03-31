import java.util.Random;

public class Ex_Random {
    public static void main(String[] args) {
        new Ex_Random();
    }

    public Ex_Random(){
        //Geraçao aleatoria de tens do vetor;
        float vet [] = new float[10];
        for (int i = 0; i < vet.length; i++) {
            vet[i] = geraFloat();
        }
        visualizaVetor(vet);
    }

    //gera numeros entre 0,0 e 1,0
    public float geraFloat(){ 
        Random rnd = new Random();
        float numero = rnd.nextFloat();
        return (numero * 10);
    }

    public static void visualizaVetor(float vetor[]) {
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i]+ " || ");
        }
        System.out.println();
    }
    
}
