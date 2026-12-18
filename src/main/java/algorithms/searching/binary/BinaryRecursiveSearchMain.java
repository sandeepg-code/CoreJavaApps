package algorithms.searching.binary;

public class BinaryRecursiveSearchMain {

    public static void main(String[] args) {
        int[] arr = getIntArray();
        int data = 11;
        int low = 0;
        int high = arr.length-1;

        int searchDataIndex = BinaryRecursiveSearchMain.recursiveSearch(arr, low, high, data);
        System.out.println("Search Result Data Index: " + searchDataIndex + " data found: " + (searchDataIndex!=-1?getIntArray()[searchDataIndex]:searchDataIndex));
    }

    public static int recursiveSearch(int[] arr, int low, int high, int data) {
        int mid = low + (high-low)/2; // To avoid Overflow.

        if (low > high)
            return -1;

        if (arr[mid] == data)
            return mid;
        else if (arr[mid] < data)
            return recursiveSearch(arr, mid+1, high, data);
        else
            return recursiveSearch(arr, low, mid-1, data);
    }

    public static int[] getIntArray() {
        int[] arr = {4,5,8,9,11,12,14};
        return arr;
    }
}
