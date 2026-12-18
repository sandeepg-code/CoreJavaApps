package algorithms.sorting.bubble.problems;

import algorithms.sorting.bubble.BubbleSortMain;

/**
 *
 */
public class GeekForGeeksProblems {

    public static void main(String[] args) {
        int arr[] = new GeekForGeeksProblems().getProblemSets();
        new GeekForGeeksProblems().processBubbleSortProblems(arr);
    }

    private void processBubbleSortProblems(int[] arr) {
        BubbleSortMain bubbleSortMain = new BubbleSortMain();
        //bubbleSortMain.optimizedBubbleSort(arr);
        //bubbleSortMain.bubbleSort(arr);
        bubbleSortMain.geekForGeeksBubbleSort(arr);
    }

    private int[] getProblemSets() {
        int arr[]  = {24, 18, 38, 43, 14, 40, 1, 54};
        int arr2[] = {4, 1, 3, 9, 7};
        int arr3[] = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};

        return arr;
    }
}
