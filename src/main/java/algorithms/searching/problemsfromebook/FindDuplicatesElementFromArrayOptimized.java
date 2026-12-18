package algorithms.searching.problemsfromebook;

import algorithms.AlgorithmUtil;
import algorithms.sorting.bubble.BubbleSortMain;

public class FindDuplicatesElementFromArrayOptimized {

    public static void main(String[] args) {
        int arr[] = getArray();
        checkDuplicatesSorting(arr);
    }

    public static void checkDuplicatesSorting(int[] arr) {
        System.out.println("First Sorting the original array: " + AlgorithmUtil.displayNumArr(arr));
        BubbleSortMain bubbleSortMain = new BubbleSortMain();
        bubbleSortMain.bubbleSort(arr);
        System.out.println("Sorted Array: " + AlgorithmUtil.displayNumArr(arr));

        System.out.println("Searching for Duplicate elements.");
        for(int i=0; i<arr.length; i++) {
            if (arr[i] == arr[i+1]) {
                System.out.println("Duplicate element " + arr[i] + " found at " + i + ", " + (i+1));
                return;
            }
        }
    }

    public static int[] getArray() {
        int[] arr = { 4,3,5,6,7,1,3};
        return arr;
    }

}
