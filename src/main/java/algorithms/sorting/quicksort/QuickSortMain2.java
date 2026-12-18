package algorithms.sorting.quicksort;

/**
 * Source: Data Structures and Algorithms - Narasimha Karumanchi
 */
public class QuickSortMain2 {
    public static void main(String[] args) {

        //int[] arr = {10, 30, 80, 90, 40, 50, 70};
        int[] arr = {10, 8, 5, 15, 6};

        System.out.println("Original Array: " + displayNumArr(arr));
        quickSort(arr, 0, arr.length-1);
        System.out.println("Sorted Array: " + displayNumArr(arr));
    }

    public static void quickSort(int arr[], int low, int high) {
        int pivot;

        /* Termination condition! */
        if (high > low) {
            pivot = partition(arr, low, high);
            quickSort(arr, low, pivot-1);
            quickSort(arr, pivot+1, high);
        }
    }

    public static int partition(int arr[], int low, int high) {
        int left = low;
        int right = high;
        int pivotElement = arr[low];

        while (left < right) {
            //System.out.println("Left: " + left +", Right: " + right + ", pivotElement: " + pivotElement);
            // Move left while element < pivotElement
            while (arr[left] <= pivotElement)
                left++;
            // Move right while element > pivotElement
            while (arr[right] > pivotElement)
                right--;
            if (left < right)
                swap(arr, left, right);
        }

        // right is final position for the pivot
        arr[low] = arr[right];
        arr[right] = pivotElement;
        return right;
    }

    public static void swap(int[] arr, int left, int right) {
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
}
