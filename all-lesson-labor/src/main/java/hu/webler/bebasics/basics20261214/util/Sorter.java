package hu.webler.bebasics.basics20261214.util;

public class Sorter {
    public int[] sortedArray(int[] numbers) {
        BubbleSorter sorter = new BubbleSorter();
        //BP
        return sorter.bubbleSort(numbers);
    }

    public void printArray(int[] numbers) {
        for (int number : numbers) {
            System.out.println("Ez a szám: " + number);
        }
    }
}
