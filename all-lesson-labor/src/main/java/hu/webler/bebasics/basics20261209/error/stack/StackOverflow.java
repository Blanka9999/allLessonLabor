package hu.webler.bebasics.basics20261209.error.stack;

public class StackOverflow {
    static void main() {
        //receRuca();
    }

    private static void receRuca() {
        receRuca();
    }
    //Exception in thread "main" java.lang.StackOverflowError
    //Process finished with exit code 1
}

