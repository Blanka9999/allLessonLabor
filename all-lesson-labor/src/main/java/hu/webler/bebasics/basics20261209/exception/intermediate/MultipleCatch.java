package hu.webler.bebasics.basics20261209.exception.intermediate;

public class MultipleCatch {
    private MultipleCatch() {

    }

    public static void MCDemo() {
        try {
            noText();
        } catch (ArithmeticException e) {
            System.out.println("Aritmetikai kivétel elkapva.");
            e.printStackTrace();
        } catch (NullPointerException e) {
            System.out.println("NullPointerException elkapva.");
            e.printStackTrace();
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("StringIndexOutOfBoundsException elkapva.");
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Kivétel elkapva.");
            e.printStackTrace();
        }
    }

    private static void noText() {
        String empty = null;
        System.out.println(empty.length());
    }
}
