package hu.webler.bebasics.basics20261214;

import hu.webler.bebasics.basics20261214.util.Sorter;

public class DebugApp {
    static void main() {
        int[] numbers = {49, 65, 23, 56, 47, 93};
        //BP
        Sorter sorter = new Sorter();
        //BP
        int[] sortedNumbers = sorter.sortedArray(numbers);
        sorter.printArray(sortedNumbers);
    }
}
