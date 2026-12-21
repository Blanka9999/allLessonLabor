package hu.webler.bebasics.basics20261118;

public class primitiveVariable {
    //static miatt az o-hoz tartozik, de nem az osztály példánya
    public static byte numBEat = 111;
    public static boolean isLocked;

    static void main() {
        short sN = 11;
        long hair = 9223372036854775807L;
        hair++;
        System.out.println(hair); //-9223372036854775808
        hair++;
        System.out.println(hair);
        hair++;
        System.out.println(hair);
        hair += 100;
        System.out.println(hair);
        hair += 99999999999999999L;
        System.out.println(hair);
        hair += 999999999999999999L;
        System.out.println(hair); // -8123372036854775708
        char l1 = 'A';
        char l2 = '\u0000';
        char l3 = 'B';
        char l4 = 'C';
        System.out.println("ABC: " + l1 + l2 + l3 + l2 + l4);
        System.out.println("Boolean alapértéke: " + isLocked);
        System.out.printf("ABC souf-al: " + l1 + l2 + l3 + l2 + l4);
        System.out.printf(" ABC souf-al: " + l1 + l2 + l3 + l2 + l4 + "\n");
        System.out.println("Ebben a szövegben\ttabulátort használok.\nitt pedig sortörést.");
        System.out.println("\"Így 'kell' idézőjelek közé írni.\"");

        //Még sokféle formátumot be lehet állítani a kódban a szöveg előnyösebb megjelenítéséért.
        //idézőjel -> string literal -> SP
        //formázott szöveg -> heap
        //összefűzés -> heap
    }
}
