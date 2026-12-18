package algorithms.sorting.merge;

/**
 * Source: https://www.scaler.com/topics/data-structures/merge-sort-algorithm/
 *
 * Merge Sort is a Divide and Conquer algorithm. It divides the input array into two halves, calls itself
 * for the two halves, and then merges the two sorted halves.
 */
public class MergeSortMain {

    public static void main(String[] args) {
        int arr[] = getIntArrays();
        System.out.println("Original Array: " + new MergeSortMain().displayNumArr(arr));
        new MergeSortMain().mergeSort(arr, 0, arr.length-1);
        System.out.println("Sorted Array: " + new MergeSortMain().displayNumArr(arr));
    }

    private void merge(int sorted[], int start, int mid, int end) {
        // Create arr1 = A[start..mid] and arr2 = A[mid+1..end]
        int m1 = mid - start+1;
        int m2 = end - mid;

        int arr1[] = new int[m1];
        int arr2[] = new int[m2];

        for(int i=0; i<m1; i++)
            arr1[i] = sorted[start+i];
        for(int j=0; j<m2; j++)
            arr2[j] = sorted[mid+1+j];

        // Maintain current index of sub-arrays and main array
        int i,j,k;
        i=0;
        j=0;
        k=start;

        // Until we reach the end of either arr1 or arr2, pick larger among elements arr1 and arr2 and
        // place them in the correct position at sorted[start..end]
        while (i<m1 && j<m2) {
            if (arr1[i] <= arr2[j]) {
                sorted[k] = arr1[i];
                i++;
            } else {
                sorted[k] = arr2[j];
                j++;
            }
            k++;
        }

        // When all elements are traversed in either arr1 or arr2, pick up the remaining elements and put in sorted[start..end]
        while (i<m1) {
            sorted[k] = arr1[i];
            i++;
            k++;
        }

        while (j<m2) {
            sorted[k] = arr2[j];
            j++;
            k++;
        }

    }

    private void mergeSort(int sorted[], int start, int end) {
        if (start < end) {
            // mid is the point where the array is divided into two sub-arrays.
            int mid = (start + end) / 2;

            mergeSort(sorted, start, mid);
            mergeSort(sorted, mid+1, end);

            // Merge the sorted sub-arrays
            merge(sorted, start, mid, end);
        }
    }

    private String displayNumArr(int[] numArr) {
        String numArrStr="";
        for (int i=0; i<numArr.length; i++)
            numArrStr = numArrStr + numArr[i] + " ";
        return numArrStr;
    }

    private static int[] getIntArrays() {
        //int arr[] = {6,5,12,10,10,9,1};
        //int arr[] = {5,2,1,3};
        //int arr[] = {5,2,1,7,3};
        int arr[] = {22,4,17,6};
        return arr;
    }
}
