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

    public static void everendingZeroDivision() {
        try {
            zeroDivision();
        } finally {
            orezDivision();
        }
    }

    static void crush() {
        crush();
    }

    static void jvmcrush() {
        System.out.println("You'll get crashed now by jvmcrush.");
        jvmcrush();
    }

    static void zeroDivision() {
        System.out.println("teszta");
        int teszta = 6/0;
        System.out.println("Én vagyok az eredeti metódus.");
    }

    static void orezDivision() {
        System.out.println("atzset");
        int atzset = 0/9;
        System.out.println("Én csak egy copy metódus vagyok.");
        int farfalle = 0/3;
        System.out.println("A farfalle csokornyakkendő alakú olasz tészta");
        int tortellini = 2/2/2;
        System.out.println("A tortellinit megtöltik sonkapéppel");
        System.out.println("Eddig szórakoztunk a tésztákkal, de mostmár itt egy division by zero exception:");
        int penne = 7/0;
    }

}
