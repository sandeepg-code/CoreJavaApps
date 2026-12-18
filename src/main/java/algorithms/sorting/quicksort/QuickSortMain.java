package algorithms.sorting.quicksort;

/**
 * Source: https://www.scaler.com/topics/data-structures/quick-sort-algorithm/
 */
public class QuickSortMain {

    public static void main(String[] args) {
        //int[] arr = {10, 30, 80, 90, 40, 50, 70};
        int[] arr = {10, 8, 5, 15, 6};

        System.out.println("Original Array: " + displayNumArr(arr));
        quickSort(arr, 0, arr.length-1);
        System.out.println("Sorted Array: " + displayNumArr(arr));
    }

    /**
     * Method to find the partition position
     * @param arr
     * @param low
     * @param high
     * @return
     */
    public static int partition(int[] arr, int low, int high) {
        // selecting the rightmost element as pivot
        int pivot = arr[high];

        // setting the left pointer to point at the lowest index initially
        int left = low;

        // setting the left pointer to point at the lowest index initially
        int right = high-1;

        // running a loop till left is smaller than right
        while (left <= right) {

            // incrementing the value of left until the value at left-'th index is smaller than pivot
            while (arr[left] < pivot) {
                left++;
            }

            // decrementing the value of right until the value at right-'th index is greater then pivot
            while (arr[right] > pivot) {
                right--;
            }

            if (left < right) {
                // swapping the elements at left & right index
                swap(arr, left, right);
            }
        }

        // swapping pivot with the element where left and right meet.
        swap(arr, left, right);

        return left;
    }

    public static void swap(int[] arr, int left, int right) {
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }

    public static void quickSort(int arr[], int low, int high) {
        if (low < high) {
            // since this function returns the point where the array is partitioned, it is used
            // to track the sub-arrays/partitions in the array
            int pi = partition(arr, low, high);

            // recursively calling the function on left sub-array
            quickSort(arr, low, pi-1);

            // recursively calling the function on right sub-array
            quickSort(arr, pi+1, high);
        }
    }

    private static String displayNumArr(int[] numArr) {
        String numArrStr="";
        for (int i=0; i<numArr.length; i++)
            numArrStr = numArrStr + numArr[i] + " ";
        return numArrStr;
    }
}
