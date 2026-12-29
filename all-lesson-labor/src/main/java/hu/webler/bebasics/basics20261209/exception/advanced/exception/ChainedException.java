package hu.webler.bebasics.basics20261209.exception.advanced.exception;

public class ChainedException {
    static void main() {
        demo();
    }

    private static void demo() {
        try {
            try {
                int kifli = 6/0;
            } catch (ArithmeticException e) {
                System.out.println("Első catch nem kapja el a kivételt.");
                throw new ArithmeticException();
            }
        } catch (ArithmeticException e) {
            System.out.println("Elkaptuk.");
            System.out.println("Szöveg hozzá: " + e.getMessage() + "");
            System.out.println("Oka: " + e.getCause());
            e.printStackTrace(System.out);
        }
    }
}
