package hu.webler.bebasics.basics20261209.exception.basic;

public class CatchWithReturnAndBreak {
    private CatchWithReturnAndBreak() {

    }

    public static void breakReturnLoop() {
        try {
            for ( int i = 0; i <= 5; i++) {
                if (i == 3) {
                    //break;
                    danger();
                } else {
                    System.out.println("A szám: " + i);
                }
            }
            System.out.println("Vége a for ciklusnak.");
        } catch (Exception e) {
            System.out.println("Hibára futottunk, catch ág: ");
            e.printStackTrace();
            return;
        } finally {
            System.out.println("Finally-ban vagyunk - Tényleg mindig lefut.");
        }
    }

    public static void danger() {
        int nummie = 10/0;
    }
}
