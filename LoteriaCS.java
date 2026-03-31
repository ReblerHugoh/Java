import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class LoteriaCS {
    public static void main(String[] args) {
        Scanner lt = new Scanner(System.in);

        int aposta = 0;

        ArrayList<String> apostadores = new ArrayList<>();
         apostadores = new ArrayList<>();

        while (apostadores.size()<=10) {
            for (int i = 0; i < 1; i++) {
                System.out.println("Informe o seu nome: Apostador Nº");
                String luck = lt.next();

                System.out.println("Digite os numeros que deseja apostar: ");
                System.out.println("(no max. 4 numeros e de 0 a 9)");
                aposta = lt.nextInt();
            }

            //Verificação

            

        }
    }
}
