package hu.webler.bebasics.basics20261130;

import java.util.Scanner;

public class SwitchCaseWithLambda {
    static void main() {
        Scanner kiseger = new Scanner(System.in);
        System.out.println("Add be a helyezésed!");
        int userInput = kiseger.nextInt();
        dropPlace(userInput);
        //System.out.println(medalMaterial);
    }

    static String dropPlace ( int runnerNumber ) {
        String medalMaterial = switch ( runnerNumber ) {
            case 1 -> "gold";
            case 2 -> "silver";
            case 3 -> "bronze";
            case 4 -> "cookie";
            default -> "invalid number";
        };
        System.out.println("A medálod ebből az anyagból készült: " + medalMaterial);
        return medalMaterial;
        // return value of the method is never used
    }
}
