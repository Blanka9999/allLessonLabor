package hu.webler.bebasics.basics20261125;

import java.util.Scanner;

public class IntInputStringOutput {
    static void main() {
        int customerNumber;
        Scanner kiscica = new Scanner(System.in);
        System.out.println("Add meg a sorszámot!");
        customerNumber = kiscica.nextInt();
        System.out.println("A sorszám: " + customerNumber);
        doktorBeutalo(customerNumber);
    }
        static String doktorBeutalo (int betegSzam) {
            String doktorAjto;
            if (betegSzam >= 5 && betegSzam < 8 && betegSzam != 7) {
                doktorAjto = "Ortopédia";
            } else if (betegSzam < 5) {
                doktorAjto = "Fül-Orr-Gégészet";
            } else {
                doktorAjto = "Ismeretlen";
            }
            System.out.println("Az alábbi orvosi vizsgálatra menjen: " + doktorAjto);
            return doktorAjto;
        }




}
