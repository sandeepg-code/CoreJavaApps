package algorithms.sorting.bubble;

/**
 * Bubble sort, also known as sinking sort, is the easiest sorting algorithm. It works on the idea of repeatedly comparing the adjacent elements,
 * from left to right, and swapping them if they are out-of-order.
 */
public class BubbleSortMain {
    public static void main(String[] args) {
        //int arr[] = {5,3,4,2};
        int arr[] = {9,7,8,2};
        //new BubbleSortMain().bubbleSort(arr);
        new BubbleSortMain().optimizedBubbleSort(arr);
    }

    public void bubbleSort(int arr[]) {
        int size = arr.length;
        System.out.println("------------ Bubble Sort -------------");
        System.out.println("=======> Original Array: " + displayNumArr(arr));
        //System.out.println("Array length: " + size);
        // loop over array elements
        for (int i=0; i<size-1; i++) {
            //System.out.println("i: " + i + " and (size-i): " + (size-i));

            // loop to compare array elements
            for (int j=0; j<size-i; j++) {
                //System.out.println("j: " + j);

                // compare two adjacent elements
                if ( (j+1)<(size-i) && (arr[j] > arr[j+1]) ) {

                    // swap if elements are out-of-order
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println("=======> Sorted Array: " + displayNumArr(arr));
    }

    public void optimizedBubbleSort(int[] arr) {
        int size = arr.length;

        System.out.println("------------ Optimized Bubble Sort -------------");
        System.out.println("=======> Original Array: " + displayNumArr(arr));
        // Loop over array elements
        for (int i=0; i<(size-1); i++) {

            // swapped variable initially set to false
            boolean swapped = false;

            // compare adjacent elements
            for (int j=0; j<(size-i); j++) {

                // comparing adjacent elements
                if ((j+1)<(size-i) && arr[j] > arr[j+1]) {

                    // swap if out-of-order
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                    // set swap to true after swapping is performed
                    swapped = true;
                }
            }

            // array is already sorted, not need to compare further
            if (!swapped) {
                break;
            }
        }
        System.out.println("=======> Sorted Array: " + displayNumArr(arr));
    }

    public void geekForGeeksBubbleSort(int[] arr) {
        System.out.println("--------------------- :: geekForGeeksBubbleSort() :: ----------------------------");
        System.out.println("=======> Sorted Array: " + displayNumArr(arr));
        int n = arr.length;
        for(int i=0; i<n-1; i++) {
            for (int j=0; j<n-i-1; j++) {
                if (arr[j] > arr[j+1]) {
                    // swap arr[j+1] and arr[j]
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println("=======> Sorted Array: " + displayNumArr(arr));
    }

    private String displayNumArr(int[] numArr) {
        String numArrStr="";
        for (int i=0; i<numArr.length; i++)
            numArrStr = numArrStr + numArr[i] + " ";
        return numArrStr;
    }
}
