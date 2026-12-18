package algorithms.searching.interpolation;

import algorithms.AlgorithmUtil;
import algorithms.searching.binary.BinaryRecursiveSearchMain;

public class InterpolationSearchMain {

    public static void main(String[] args) {
        int[] arr = getIntArray();
        int data = 11;
        int searchDataIndex = InterpolationSearchMain.interpolationSearch(arr, data);
        System.out.println("Search Result Data Index: " + searchDataIndex + " and data found: " + (searchDataIndex!=-1?getIntArray()[searchDataIndex]:searchDataIndex));
    }

    public static int interpolationSearch(int[] arr, int data) {
        System.out.println("------------------ Iterpolation Search ------------------");
        System.out.println("Origninal Array: [ " + AlgorithmUtil.displayNumArr(arr) + "] and searching for data: " + data);
        int low = 0;
        int mid;
        int high = arr.length-1;
        while(low <= high) {
            System.out.println("---- while iteration ------");
            System.out.println("(data-arr[low]): " + (data-arr[low]));
            System.out.println("(high - low): " + (high - low));
            System.out.println("(arr[high] - arr[low]): " + (arr[high] - arr[low]));
            mid = low + (((data-arr[low]) * (high - low)) / (arr[high] - arr[low]));
            System.out.println("mid index: " + mid);
            if (data == arr[mid])
                return mid + 1;
            if (data < arr[mid])
                high = mid - 1;
            else
                low = mid + 1;
        }
        return -1;
    }

    public static int[] getIntArray() {
        int[] arr = {4,5,8,9,11,12,14};
        return arr;
    }
}
