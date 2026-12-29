package hu.webler.bebasics.basics20261209.exception.advanced.exception;

public class ChainedExceptionFromAnotherMethod {
    static void main() {
        onlyOneProblem();
    }

    public static void onlyOneProblem() {
        try {
            onlyTwoProblem();
        } catch (RuntimeException e) {
            e.printStackTrace(System.out);
        }
    }

    private static void onlyTwoProblem() {
        try {
            int number = 2/0;
        } catch (ArithmeticException e) {
            throw new RuntimeException();
        }
    }
}
