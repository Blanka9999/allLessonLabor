package hu.webler.bebasics.basics20261209;

import hu.webler.bebasics.basics20261209.exception.basic.SimpleTryCatch;

import static hu.webler.bebasics.basics20261209.exception.basic.CatchWithReturnAndBreak.breakReturnLoop;
import static hu.webler.bebasics.basics20261209.exception.basic.ExceptionInFinally.*;
import static hu.webler.bebasics.basics20261209.exception.basic.FinallyExample.demoTricks;
import static hu.webler.bebasics.basics20261209.exception.basic.FinallyExample.finallyDemo;
import static hu.webler.bebasics.basics20261209.exception.basic.FinallyNotRun.exitCodeInTry;
import static hu.webler.bebasics.basics20261209.exception.basic.FinallyNotRun.neverendingCrash;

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
        try {
            neverendingCrash();
        } catch (Exception e){
            System.out.println("Ez volt a probléma:");
            e.printStackTrace();
        }

    }
}
