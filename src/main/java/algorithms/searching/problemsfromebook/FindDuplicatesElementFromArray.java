package algorithms.searching.problemsfromebook;

import algorithms.AlgorithmUtil;

/**
 * Problem-1:
 *  Given an array of n numbers, give an algorithm for checking whether there are any duplicate elements in the array or no?
 */
public class FindDuplicatesElementFromArray {

    public static void main(String[] args) {
        int[] arr = getArray();
        checkDuplicatesBruteForce(arr);
    }

    public static void checkDuplicatesBruteForce(int[] arr) {
        int len = arr.length;
        System.out.println("Searching for duplicate elements: " + AlgorithmUtil.displayNumArr(arr));
        for (int i=0; i<len; i++) {
            for (int j=i+1; j<len; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println("Duplicate element " + arr[i] + " found at " + i + ", " + j);
                    return;
                }
            }
        }
    }

    public static int[] getArray() {
        int[] arr = { 4,3,5,6,7,1,3};
        return arr;
    }
}
