package hu.webler.javadatatypes.basics20261109;

import java.math.BigDecimal;

public class javaDataType {
    static void main() {
        byte num1 = 100;
        num1 += 70; //-86
        num1 -= 86; //84
        num1 += 43; //127 (max)
        num1 ++;    //-128
        num1 ++;    //-127
        num1 -= 2;  //127
        num1 -= 127;// num1 = 0
        num1 --;    //-1

        short num2 = 32767;
        num2 ++;    //32768

        int num3 = 2_147_483_647;
        num3 ++;    //-2147483648

        long num4;
        num4 = 9_223_372_036_854_775_807L;
        num4 ++;    //-9223372036854775808

        float num5 = 9223372036854775807f;
        float fMaxNumber = Float.MAX_VALUE;
        float f2Number = fMaxNumber*2;
        float fMinNumber = Float.MIN_VALUE;
        float fNegMaxNumber = -Float.MAX_VALUE;
        float f2NegNumber = fNegMaxNumber - fMaxNumber;
        float f3NegNumber = f2NegNumber / 0.0f;
        boolean isf2NumberInfinite = Float.isInfinite(f2Number);
        boolean isfMaxNumberFinite = Float.isFinite(fMaxNumber);
        double num6 = 64.64;
        char oneLetterB = 'B';
        char oneLetterA = 'A';

        //System.out.println("num1 byte változó értéke: " + num1);
        //System.out.println("num2 short változó értéke: " + num2);
        //System.out.println("num3 int változó értéke: " + num3);
        //System.out.println("num4 long változó értéke: " + num4);
        /*
        System.out.println("fMaxNumber float legnagyobb értéke: " + fMaxNumber +
                "\nazt jelenti: +3.4028235×10^38, vagy ez:" +
                "\n340282346638528859811704183484516925440.0" +
                "\nEz felett az ún. 'POSITIVE INFINITY' történik.");
        System.out.println(f2Number);   //output: Infinity
        System.out.println("fNegNumber a float maximum negatív értéke: " + fNegMaxNumber + "" +
                "\nazaz −3.4028235×10^38\n" +
                "vagy ez:\n" +
                "-340282346638528859811704183484516925440.0");
        System.out.println("Ez a pozitív minimum érték: " + fMinNumber +
                "\nazaz 1.4×10^−45, teljesen kiírva:" +
                "\n0.0000000000000000000000000000000000000000000014");
        System.out.println("Negatív infinity is létezik: " + f2NegNumber +
                "\nha 0 floattal osztunk is elérhető: " + f3NegNumber +
                "\nMeghívható az ellenőrzésére metódus, ami ellenőrzi, hogy infinity-e:" +
                "\nEz a float szám Inifinity?: f2Number: " + isf2NumberInfinite +
                "\nEz a float véges?: fMaxNumber: " + isfMaxNumberFinite);
        System.out.println("Megadható kiíratáskor a boolean: f2Number pozitív infinity? "
                + (f2Number == Float.POSITIVE_INFINITY));
         */

        System.out.println("Double, 64 bites, kétszerese a float-nak: " + num6);
        System.out.println("char: csak 'szimpla' idézőjel közé illeszthető: " + oneLetterB + oneLetterA + oneLetterB);

        //Auto boxing, unboxing
        // Byte, Short, Integer, Long, Float, Double, Character, Boolean
        // From
        // byte, short, int, long, float, double, char, boolean
        // Kisbetűsből nagybetűs, hogy kezelni tudjuk őket metódusokkal.
        Byte num11 = num1; // autoboxing. num11 osztályba csomagolt, nem primitív, hanem objektum
        num11.byteValue(); // unboxing -> primitív értéket nyer ki
        int num = num11.intValue(); // a num11 értékét kinyeri, int-é alakítja, beleteszi a num int-be
        int num11B = num11; // itt megcsinálta az autoboxing-ot a háttérben, az intValue() hívás felesleges!
        // azaz itt egy egyszerűsítés történt, egyben beletette int változóba, unboxingolta és int-é tette a Byte-ot.

        String somethingCreated = ":)";
        String nothingCreated;
        System.out.println(somethingCreated);
        System.out.println("String: immutable Object. Nem változtatható meg, csak ahova mutat annak beltartalma.");

    }
}
