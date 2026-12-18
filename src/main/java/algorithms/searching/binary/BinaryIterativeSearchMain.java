package algorithms.searching.binary;

import algorithms.AlgorithmUtil;

public class BinaryIterativeSearchMain {

    public static void main(String[] args) {
        int data = 11;
        int searchDataIndex = BinaryIterativeSearchMain.iterativeSearch(getIntArray(), data);
        System.out.println("Search Result: " + searchDataIndex + " data: " + (searchDataIndex!=-1?getIntArray()[searchDataIndex]:searchDataIndex));
    }

    public static int iterativeSearch(int[] arr, int data) {
        System.out.println("------------------ Binary iterativeSearch() ------------------");
        System.out.println("Origninal Array: [ " + AlgorithmUtil.displayNumArr(arr) + "] and searching for data: " + data);
        int low=0;
        int high=arr.length-1;
        int mid;
        while (low <= high) {
            mid = low + (high-low)/2; // to avoid overflow.
            if (arr[mid] == data)
                return mid;
            else if (arr[mid] < data)
                low = mid+1;
            else
                high = mid-1;
        }
        return -1;
    }

    public static int[] getIntArray() {
        int[] arr = {4,5,8,9,11,12,14};
        return arr;
    }
}
