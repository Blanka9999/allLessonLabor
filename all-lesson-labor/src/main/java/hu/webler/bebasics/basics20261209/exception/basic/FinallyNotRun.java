package hu.webler.bebasics.basics20261209.exception.basic;

public class FinallyNotRun {
    private FinallyNotRun () {

    }

    public static void exitCodeInTry() {
        try {
            System.out.println("Kilépés:");
            System.exit(0);
            System.out.println("Ez sem fut le.");
        } finally {
            System.out.println("Ez már nem fog lefutni");
        }
    }

    public static void neverendingCrash() {
        try {
            crush();
        } finally {
            jvmcrush();
        }
    }

    static void crush() {
        crush();
    }

    static void jvmcrush() {
        jvmcrush();
    }

}
