package algorithms.searching.linear.unsorted;

import algorithms.AlgorithmUtil;

public class UnsortedLinearSearchMain {

    public static void main(String[] args) {
        int data = 11;
        UnsortedLinearSearchMain.unsortedSearch(getIntArray(), data);
    }

    public static void unsortedSearch(int[] arr, int data) {
        System.out.println("---------------------- unsortedSearch() ----------------------");
        System.out.println("Original Array: " + AlgorithmUtil.displayNumArr(arr) + " and Searching for data: " + data);
        for (int i=0; i<arr.length; i++) {
            if (data == arr[i]) {
                System.out.println("Found data: " + arr[i] + " at index: " + i);
                break;
            }
        }
    }

    public static int[] getIntArray() {
        int[] arr = {5,9,12,8,11,4};
        return arr;
    }


}
