package hu.webler.bebasics.basics20261130.FutureThings;

public class Printer {

    //üres privát konstruktor
    private Printer() {

    }

    // a másik osztály objektuma kiíratható lenne Object bemenettel
    public static void print(String text) {
        System.out.println(text);
    }
}
