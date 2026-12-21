package hu.webler.javadatatypes.basics20261116;

public class StringEquals {
    static void main() {
        String food1 = "chicken";
        food1 += " nugget";
        // runtime összefűzés (háttérben StringBuilder) új objektumot hoz létre a heap-en, de nem a String pool-ban
        System.out.println(food1);

        // compile-time konstans ami a String pool-ba kerül
        String food2 = "chicken" + " nugget";
        System.out.println(food2);

        //összehasonlítás
        boolean isTheSameFood12 = food1 == food2;
        System.out.println("Food 1, 2 ugyanazok?: " + isTheSameFood12); //F
        boolean isEqualFood12 = food1.equals(food2);
        System.out.println("Food 1, 2 egyformák?: " + isEqualFood12); //T

        // fo = string literal, megy a SP-ba.
        String fo = "chicken";
        String food3 = fo + " nugget";
        System.out.println(food1 == food3); //F
        System.out.println(food1.equals(food3)); //T

        String food4 = "chicken" + " nugget";
        String food5 = "chicken" + " nugget";
        System.out.println(food5 == food4); //T

        String food6 = new String ("chicken nugget");
        String food7 = new String ("chicken nugget");
        System.out.println(food6 == food7); //F
    }
}
