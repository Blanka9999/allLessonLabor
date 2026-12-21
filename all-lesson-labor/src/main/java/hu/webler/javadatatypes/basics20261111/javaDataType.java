package hu.webler.javadatatypes.basics20261111;

import org.w3c.dom.ls.LSOutput;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class javaDataType {

    public static int counter;

    static void main() {

        String teacher = "Rozi néniii";

        String[] names = new String[7];
        int[] heights = new int[]{165, 171, 198, 180, 185};
        List<String> firstNames = new ArrayList<>();

        int length = names.length;
        System.out.println("Names length: " + length);
        length = heights.length; // felülírás
        System.out.println("Heights length: " + length);
        length = teacher.length();
        System.out.println("Rozi néni ennyi karakterből áll (szóköz beleszámít): " + length);
        int size = firstNames.size();
        System.out.println("firstNames array list's length: " + size); //üres
        firstNames.add("Blanka");
        size = firstNames.size();
        System.out.println("firstNames hossza 1 névvel benne: " + size);

        // indexek
        String tree = "Linden";
        System.out.println("Tree's 4th character is " + tree.charAt(3));
        int[] tankV = {10, 30, 60, 100};
        System.out.println("Volume of tank 3 is " + tankV[2] + " l");

        // metódusok
        String hello = "Good morning!";
        System.out.println(hello.toUpperCase());
        System.out.println(hello.concat("Blanka"));
        System.out.println(hello.substring(0,4));
        LocalDateTime todayIs = LocalDateTime.now();
        System.out.println(todayIs);

        // String egyenlőség ellenőrzés, stack, heap, String pool
        //nevek inicializálása
        String name1 = "Toto"; //String literal letrejon a String poolban
        String name2 = "toto"; // Stringpoolban, nem ugyanoda mutat, mint name1
        String name3 = "Toto"; // SP-ban ugyanarra mutat, mint name1
        String name4 = new String ("Toto"); // new String-új objektum a heap-en, SP-ba nem kerül be.

        // logikai változók megadása
        boolean isSame12 = name1 == name2; //F
        boolean isSame13 = name1 == name3; //T
        boolean isSame14 = name1 == name4; //F
        System.out.println(name1.equals(name4)); //T
        boolean isSameIgnoreCase12 = name1.equalsIgnoreCase(name2); //T


    }
}
