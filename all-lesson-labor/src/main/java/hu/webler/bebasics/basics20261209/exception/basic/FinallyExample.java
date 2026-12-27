package hu.webler.bebasics.basics20261209.exception.basic;

public class FinallyExample {
    private FinallyExample() {

    }

    public static void finallyDemo() {
        try {
            System.out.println("Hello! Van egy 5 elemű tömb, a 6-at keressük!");
            int numbers[] = {12, 23, 34, 45, 56};
            System.out.println("A 6. elem: " + numbers[5]);
            System.out.println("Itt vagyok még a try-ban?");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Nincs is hatodik elem, a catch-be kerültünk.");
            e.printStackTrace();
        } finally {
            System.out.println("Finally mindig lefut, most is!");
        }
    }

    public static void demoTricks() {
        try {
            System.out.println("Tömb 3. eleme: ");
            int[] numby = {22, 33};
            System.out.println(numby[1]);
            throw new ArrayIndexOutOfBoundsException();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Átkerültünk a catch-be!");
            e.printStackTrace();
        } finally {
            System.out.println("Finally mindig lefut.");
        }
        // mivel lefutott a try, exit(0) lesz!
    }
}
