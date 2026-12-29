package hu.webler.bebasics.basics20261209;

import hu.webler.bebasics.basics20261209.exception.basic.SimpleTryCatch;

import static hu.webler.bebasics.basics20261209.exception.basic.CatchWithReturnAndBreak.breakReturnLoop;
import static hu.webler.bebasics.basics20261209.exception.basic.ExceptionInFinally.*;
import static hu.webler.bebasics.basics20261209.exception.basic.FinallyExample.demoTricks;
import static hu.webler.bebasics.basics20261209.exception.basic.FinallyExample.finallyDemo;
import static hu.webler.bebasics.basics20261209.exception.basic.FinallyNotRun.*;
import static hu.webler.bebasics.basics20261209.exception.intermediate.MultipleCatch.MCDemo;
import static hu.webler.bebasics.basics20261209.exception.intermediate.throwsexception.ThrowsExample.iThrowException;

public class Main {
    static void main() {
        //SimpleTryCatch.demo();
        //finallyDemo();
        //demoTricks();
        //breakReturnLoop();
        //exceptionInFinallyHandled();
        /*
        try {
            exceptionInFinallyThrows();
        } catch (Exception e) {
            System.out.println("Elkapva.");
        }
        try {
            exceptionInFinallyThrows();
        } catch (Exception e) {
            System.out.println("Újra elkapva. Log:");
            e.printStackTrace();
        }
         */
        //isHihiShows();
        //exitCodeInTry();
        /*
        try {
            everendingZeroDivision();
        } catch (StackOverflowError e) {
            System.out.println("Error elkapva!");
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Kivétel elkapva!");
            e.printStackTrace();
        }
         */
        //MCDemo();
        /*
        try {
            iThrowException();
        } catch (Exception e) {
            e.printStackTrace();
        }
        */
    }
}
