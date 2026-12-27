package hu.webler.bebasics.basics20261209.exception.basic;

import java.util.Arrays;

public class SimpleTryCatch {
    private SimpleTryCatch() {

    }

    public static void demo() {
        try {
            int output = 100 / 0;
            System.out.println(output);
        } catch (ArithmeticException e) {
            System.out.println("A matematikai művelet eredménye:\n" + e);
            System.out.println("A probléma:\n" + e.getMessage());
            //System.out.println("Egyben: " + e.fillInStackTrace() + " (ez ugyan az, mintha semmit nem írtunk volna az e mögé!)");
            System.out.print("Nagyon részletesen:\t");
            e.printStackTrace();
            System.out.println("Ezt is megnézem: " + Arrays.toString(e.getStackTrace()));
        }
    }
}
