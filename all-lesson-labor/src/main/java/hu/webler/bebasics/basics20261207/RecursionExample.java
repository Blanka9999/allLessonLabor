package hu.webler.bebasics.basics20261207;

import static java.lang.IO.print;

public class RecursionExample {
    static void main() {
        System.out.println("Hi there!");
        //cll();  //stackOverflowError
        warmCold(5);
        skyFloor(10,4);
    }
    static void cll() {
        cll();
    }

    static void warmCold(int maxDegree) {
        if (maxDegree == 0) {
            return;
        }
        System.out.println(maxDegree);
        warmCold(--maxDegree);
    }

    static void skyFloor (int sky, int floor) {
        if (sky == floor) {
            System.out.println("End of method, because Sky is " + sky + ", and Floor is " + floor + ".");
            System.out.println("The bird landed safely on the floor.");
            return; //se a breaky re a continue nem fog itt működni, nem loopban vagyunk.
        }
        else {
            System.out.println("Sky: "+ sky + ", Floor: "+ floor + ".");
            skyFloor(--sky, floor);
        }
    }
}
