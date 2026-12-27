package hu.webler.bebasics.basics20261209.exception.basic;

public class ExceptionInFinally {
    private ExceptionInFinally() {

    }

    public static void exceptionInFinallyHandled() {
        try {
            System.out.println("Ez a try blokk.");
        } finally {
            System.out.println("Ez az első finally blokk.");
            try {
                int hamburger = 10/0;
            } catch (Exception e) {
                System.out.println("Catch-be kerültünk");
                e.printStackTrace();
            } finally {
                System.out.println("Ez a második finally blokk.");
            }
        }

    }

    public static void exceptionInFinallyThrows() throws ArithmeticException {
        try {
            System.out.println("Throws van és ez itt a try blokk.");
        } finally {
            int nokedli = 3/0;
            System.out.println("hihii"); //nem íródik ki!
        }
    }

    public static void isHihiShows() {
        try {
            System.out.println("Try blokk 1.");
        } finally {
            System.out.println("Finally blokk 1.");
            //int brokkoli = 7/0;
            System.out.println("Hihii");
            try {
                System.out.println("Ez a második try.");
            } catch (Exception e){
                System.out.println("Catch ágba kerültünk. Ez a hiba:");
                e.printStackTrace();
            } finally {
                System.out.println("Na ez mindig lefut, nesze egy hibaa");
                int feherrepa = 8/0;
            }
        }
    }
}
