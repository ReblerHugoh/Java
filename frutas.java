//Teste com base na TABELA ASCII

public class frutas {
    public static void main(String[] args) {
        String fruit01 = "Morango";
        String fruit02 = "Melão";

        if (fruit01.compareTo(fruit02) > 0) {
            System.out.println(fruit01);
        }else{
            System.out.println(fruit02);
        }

        System.out.println(fruit01.compareTo(fruit02));
        System.out.println(fruit01.compareTo(fruit01));
        System.out.println(fruit02.compareTo(fruit01));

        if (fruit01.compareToIgnoreCase(fruit02) > 0) {
            System.out.println(fruit01);
        } else {
            System.out.println(fruit02);
        }

        if (fruit01.equals(fruit02)) {
            System.out.println("Frutas iguais");
        } else {
            System.out.println("Frutas diferentes");
        }

        char a = 'C';
        char b = 'a';

        if (a > b) System.out.println(b+" - Vem primeiro, depois - "+a);
        else if (a < b) System.out.println(a+" - Vem primeiro, depois - "+b);
        else System.out.println("Os caracteres são iguais");
    }
}
