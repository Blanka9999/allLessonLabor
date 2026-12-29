package hu.webler.bebasics.basics20261209.exception.intermediate.throwsexception;

import static hu.webler.bebasics.basics20261209.exception.intermediate.throwsexception.ThrowsExample.iThrowException;

public class MethodThrows {
    MethodThrows() {

    }

    static void main() {
        String name = "";
        try {
            iThrowException();
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            name = iThrowException();
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println(name);
    }
}
