package hu.webler.bebasics.basics20261209.exception.intermediate.throwsexception;

public class ThrowsExample {
    private ThrowsExample() {

    }

    public static String iThrowException() throws Exception {
        throw new Exception("Hello I am an exception!");
    }
}
