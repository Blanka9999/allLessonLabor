package hu.webler.javadatatypes.basics20261111;

import java.util.Objects;

public class arrayExample {
    static void main() {
        char[] name = {'B', 'l', 'a', 'n', 'k', 'a'};
        System.out.println(name);

        // String és memória cím
        System.out.println("" + name); //ez kiad egy memória címet
        System.out.println(name.toString()); // ez is mcímet ad
        System.out.println((Object) name); // ez is mcímet ad
        //overload és override vétele átalakításkor
    }
}
