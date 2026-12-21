package hu.webler.bebasics.basics20261118;

import java.math.BigDecimal;

public class WrapperClass {
    static void main() {
        int primiTeve = 202;

        // auto boxing (java intézi nekünk) Legegyszerűbb
        Integer boxedTeve = primiTeve;

        // unboxing - legegyszerűbb
        primiTeve = boxedTeve;

        // Unnecessary boxing or explicit boxing:
        Integer boxoloTeve = Integer.valueOf(primiTeve);

        //Faktoriális. Nagy számoknál előfordul
        BigDecimal bigFish = new BigDecimal("999999999888888887777777666666555554444333221");

        int smallNum = 4;
        Double doubleNumber = Double.valueOf(smallNum);

        Double duobleNumber = (double) smallNum;
    }
}
