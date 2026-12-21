package hu.webler.javadatatypes.basics20261116;

import java.util.ArrayList;
import java.util.List;

public class Oop {
    static void main() {
        int[] nums = {1, 2, 3, 4};
        List<Integer> list = new ArrayList<>();

        //hozzáadjuk az elemeket a tömbhöz
        for (int num : nums) {
            list.add(num);
        }

        //minden elem kiíratása sorokba
        list.forEach(System.out::println);

        //első elem kiszedése
        int firstNum = list.getFirst();
        System.out.println(firstNum);

        // wrapper class
        Integer wrapMyNum = Integer.valueOf(firstNum);
    }
}
