package hu.webler.bebasics.basics20261207;

import static hu.webler.bebasics.basics20261202.Printer.print;

public class ForLoop {
    static int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    static String foundNumber = "Megvan!";
    static String Serpeno = "-------------";

    static void main() {
        //forEachLoop();
        //forBreakLoop();
        //forContinueLoop();
        //forReturnLoop();
        forReturnContinueBreakLoop();
        testMethod();
    }

    static void forEachLoop() {
        for (int num : numbers) {
            if ( num == 6) {
                print(foundNumber);
                print(Serpeno);
            }
        }
    }

    static void forBreakLoop() {
        for (int num : numbers) {
            if (num == 8) {
                print(foundNumber);
                print(num + "");
                break;
            }
            else {
                print(num + "");
            }
        }
        print(Serpeno);
    }

    static void forContinueLoop() {
        for (int num : numbers) {
            if (num == 8) {
                //print(foundNumber);
                //print(num + "");
                continue;
            }
            else {
                print(num + "");
            }
        }
        print(Serpeno);
    }

    static void forReturnLoop() {
        for (int num : numbers) {
            if (num == 8) {
                return;
            }
            else {
                print(num + "");
            }
            System.out.println("Test");
        }
    }

    static void forReturnContinueBreakLoop() {
        for (int nom : numbers) {
            if (nom == 8) {
                System.out.println("Ezután lép be a return-be.");
                forReturnLoop();
            }
            else if (nom == 9) {
                System.out.println("Ez itt a " + nom +". szám.");
                break;
            }
            else {
                print(nom + "");
                continue;
            }
            System.out.println("Lement egy kör, de nem íródom ki continue esetén.");
        }
        System.out.println("Break bekövetkezett.");
    }

    static void testMethod() {
        print("Futok?");
    }
}
