package hu.webler.javadatatypes.basics20261116;

public class StringManipulation {
    /*Az alábbiakat kell meghatározni egy változó létrehozásánál:
    scope - pl. block, method or class (ezt meghatározzuk és - az alapján tesszük valahova! Ez lesz a létrehozás helye, pl egy loopon belül, osztályban, package-ban,)
    visibility - public, private, protected, package-private
    other info such as static, final
    type (String, int, byte, short, long, stb)
    name of the variable (hiszen erre hivatkozva használjuk!)
    érték (vagy van vagy nincs, de ha nincs is kap default-ot)
     */
    private static final String kutyi = "Borzinéni";
    public static String streetLight = "Bob";
    private static String coffeeMug = "Mexico";
    static String task = "Dishes";
    //instance variable - példány szintű. Ha static lenne, tudnánk mit kezdeni vele!
    String unReachable = "get me if you can";

    static void main() {
        String pillowCase = "Dotted";
        pillowCase = "Floral";
        streetLight = "Pepa";
        System.out.println(streetLight);
        System.out.println(pillowCase);
        coffeeMug = "Indonesia";
        System.out.println(coffeeMug);
        task = "Washing machine";
        System.out.println(task);
        //unReachable = "can't get you";
        //unReachable = renameUnreachable(unReachable); -> nem fog működni. Objektum kellene!

    }
    //nem fog működni objektum nélkül
    private static String renameUnreachable (String unRich) {
        unRich = "I got you";
        System.out.println(unRich);
        return unRich;
    }

}
