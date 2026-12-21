package hu.webler.bebasics.basics20261118;

public class Scope {
    public static byte bajtNum = 100;

    // A main végrehajt, de nem ad vissza semmit. Azaz a JVM-nek nem ad vissza semmit.
    // pl: metódus hívások és végrehajtások, változólétrehozás, loopok, kiíratások.
    // A void metódusok végrehajtanak parancsot, de nem adnak vissza értéket.
    static void main() {
        addNumber(bajtNum);
    }

    static byte addNumber ( byte numBear ) {
        numBear += 12;
        if (numBear < 100) {
            System.out.println("Add more");
        }
        else if (numBear == 100) {
            System.out.println("Perfect");
        }
        else {
            System.out.println("Your number is above 100.");
        }
        System.out.println("Your number: " + numBear);
        return numBear;
    }
}
