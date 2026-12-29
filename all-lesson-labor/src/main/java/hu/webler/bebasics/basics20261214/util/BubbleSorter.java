package hu.webler.bebasics.basics20261214.util;

public class BubbleSorter {
    public int[] bubbleSort(int[] numbers) {
        int length = numbers.length;
        //BP
        for (int i = 0; i < length; i++) {
            boolean isSwapped = false;

            for (int j = 0; j < length - i - 1; j++) {
                //BP
                if (numbers[j] > numbers[j + 1]) {
                    //csere; BP
                    int temp = numbers[j + 1];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                    isSwapped = true;
                }
            }
            //cserék után rendezés
            if (!isSwapped) {
                break;
            }
        }
        return numbers;
    }
}
