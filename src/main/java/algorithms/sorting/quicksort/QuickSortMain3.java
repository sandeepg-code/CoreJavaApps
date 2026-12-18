package algorithms.sorting.quicksort;

/**
 * Try on my own.
 */
public class QuickSortMain3 {

    public static void main(String[] args) {
        int[] arr = getIntegerArray();
        int low = 0;
        int high = arr.length;
        System.out.println("===> Original Array: " + displayNumArr(arr) + " with Array Size: " + high);
        quickSort(arr, low, high);
    }

    private static int[] getIntegerArray() {
        //int[] arr = {10, 30, 80, 90, 40, 50, 70};
        int[] arr = {10, 8, 5, 15, 6};
        //int[] arr = {10};
        //int[] arr = {};
        return arr;
    }

    private static void swap(int[] arr, int left, int right) {
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }

    private static String displayNumArr(int[] numArr) {
        String numArrStr="";
        for (int i=0; i<numArr.length; i++)
            numArrStr = numArrStr + numArr[i] + " ";
        return numArrStr;
    }

    public static void quickSort(int[] arr, int low, int high) {
        if (high <=0 || high == 1) {
            System.out.println("No Element to sort in array of size: " + high);
            return;
        }

    }

    private static int partition(int[] arr, int low, int high) {

        return 0;
    }
}
