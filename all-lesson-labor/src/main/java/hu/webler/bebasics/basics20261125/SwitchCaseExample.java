package hu.webler.bebasics.basics20261125;

import java.lang.classfile.instruction.SwitchCase;
import java.util.Scanner;

public class SwitchCaseExample {
    static void main() {
        Scanner kiskutya = new Scanner(System.in);
        System.out.println("Write a number.");
        int userInput = kiskutya.nextInt();
        chooseSeason(userInput);
    }
    static String season;
    static String chooseSeason ( int monthNumber ) {
        switch (monthNumber) {
            case 12, 1, 2:
                season = "Winter";
                break;
            case 3, 4, 5:
                season = "Spring";
                break;
            case 6, 7, 8:
                season = "Summer";
                break;
            case 9, 10, 11:
                season = "Autumn";
                break;
            default:
                System.out.println("Invalid input");
        }
        System.out.println("Your season: " + season);
        return season;
    }
}
