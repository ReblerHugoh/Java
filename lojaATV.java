import java.util.ArrayList;
import java.util.Scanner;

public class lojaATV {
    public static void main(String[] args) {
        Scanner pc = new Scanner(System.in);
    ArrayList<String> list = new ArrayList<>();

        Boolean continuar = true;



        while (continuar && list.size()<20){

    

        System.out.println("\nInforme o item que deseja: ");

        String item = pc.nextLine();



        boolean existe = false;



        for (String i : list) {

            if (i.equalsIgnoreCase(item)) {

            existe = true;

            }

        }



        if (existe) {

            System.out.println("Item já existente na lista");

        }else{

            list.add(item);

        }



        if (list.size() >= 10) {

            System.out.println("\nDeseja adicionar mais algum item? (s/n)");

            String resp = pc.nextLine();

            if (resp.equalsIgnoreCase("nao")) {

            continuar = false;

            }

        }

        System.out.println("\nLista Atualizada");

        for (String i : list){
            System.out.print("\n ||- "+i);

        }



        //Bubble Sort com base no Exercício em aula

        for (int i = 0; i < list.size() -1; i++) {

            for (int j = 0; j < list.size() - 1; j++) {

            if (list.get(j).compareToIgnoreCase(list.get(j + 1))>0) {

                String temp = list.get(j);

                list.set(j,list.get(j +1));

                list.set(j + 1, temp);

                }

             }

                }

            }

        

            System.out.println("|| Parabens aqui está sua Lista ||");
            System.out.println("|| Obrigado pela sua preferência||");
            System.out.println("\nLista atual: ");
            for (String i : list) {

            System.out.println("||- "+i);
        }
        pc.close();
    }
}