import java.util.ArrayList;

public class city {

    public static void main(String[] args) {
        ArrayList<String> cidades = new ArrayList<String>();
        cidades.add("São Paulo");
        cidades.add("Santos");
        cidades.add("Ribeirão Preto");

        System.out.println(cidades);
        cidades.add(0,"Campinas");
        System.out.println(cidades);
        System.out.println(cidades.get(2));
        cidades.add(3,"Mirassol");
        System.out.println(cidades);

        cidades.remove(1);
        System.out.println(cidades);

        //Size é ultilizado para contar o tamanho da Lista caso seja atualizada
        System.out.println("\n|Numero de cidades: " + cidades.size()+"|");

        //Uiliza FOR (meio de repetição para ajuadar a contagem)
        for(int i = 0; i < cidades.size(); i++){
            System.out.println(cidades.get(i));
        }

        //Ele cria uma variavel para armazenar as cidades que iram passar no laço anterior
        System.out.println("\n|Lista de cidades com o laço For-Each|");
        for (String cidade : cidades){
            System.out.println(cidade);
        }
    }
}