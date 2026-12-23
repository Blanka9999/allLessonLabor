package hu.webler.bebasics.basics20261202;

import static hu.webler.bebasics.basics20261202.Printer.print;

public class WhileLoop {
    static int[] numbers = {1, 12, 23, 34, 45, 56, 67, 78, 89, 100 };
    static int length = numbers.length;

    static void main() {
        oneNumber();
    }

    public static void oneNumber() {
        int ildi = 0;
        do {
            print(ildi+1 + ". szám: " + numbers[ildi]);
            ildi ++;
            if (ildi >= length) {
                System.out.println("Vége");
                return;
            }
        } while ( ildi < 6);
    }
}
