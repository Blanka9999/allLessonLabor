package hu.webler.bebasics.basics20261207;

import static java.lang.IO.print;

public class RecursionExample {
    static void main() {
       // System.out.println("Hi there!");
        // cll();  //stackOverflowError
       // warmCold(5);
       // skyFloor(10,4);
       // trainArrives(10);
        recursionTrain(10);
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

    static void trainArrives(int minutes) {
        for (int i = 0; i <= minutes; i++) {
            int j = 0;
            while (i < 4) {
                j++;
                System.out.println("I ate " + j +" icecream.");
                i++;
            }
        }
        System.out.println("Train arrived");
    }

    static void recursionTrain(int monutes) {
        int iceCream = 0;
        do {
            recursionTrain(--monutes);
        }
        while (monutes > 4); {
            iceCream++;
            System.out.println("i ate " + iceCream + "ice cream.");
        } //ez egyelőre stackoverflow :c
    }
}
