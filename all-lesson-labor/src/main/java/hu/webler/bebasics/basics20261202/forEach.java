package hu.webler.bebasics.basics20261202;

public class forEach {
    static int[] numbers = { 10, 20, 30, 40, 50};
    static void main() {
        numbersInText();
    }
    static void numbersInText() {
        for (int numberGo : numbers) {
            System.out.println("Number: " + numberGo);
        }
    }
}
