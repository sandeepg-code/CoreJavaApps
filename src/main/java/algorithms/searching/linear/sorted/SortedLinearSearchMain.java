package algorithms.searching.linear.sorted;

import algorithms.AlgorithmUtil;

public class SortedLinearSearchMain {

    public static void main(String[] args) {
        int data = 10;
        SortedLinearSearchMain.sortedSearch(getIntArray(), data);
    }

    public static void sortedSearch(int[] arr, int data) {
        System.out.println("------------------- sortedSearch() -------------------");
        System.out.println("Original Array: [ " + AlgorithmUtil.displayNumArr(arr) + "] and searching for data: " + data);
        for (int i=0; i<arr.length; i++) {
            if (arr[i] == data) {
                System.out.println("Found data: " + arr[i] + " at index: " + i);
                break;
            } else if (arr[i] > data) {
                System.out.println("No Data " + data + " found in given array!!!");
                break;
            }
        }
    }

    public static int[] getIntArray() {
        int[] arr = {4,5,8,9,11,12,14};
        return arr;
    }
}
