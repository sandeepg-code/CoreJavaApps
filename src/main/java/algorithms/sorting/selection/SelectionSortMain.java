package algorithms.sorting.selection;

public class SelectionSortMain {

    public static void main(String[] args) {

        /**
         * # worst case scenario
         * arr = [9,8,6,5,3,1]
         *
         * # average case scenario
         * arr = [5,2,8,4,1,6]
         *
         * # best case scenario
         * arr = [6,8,22,52,100,105]
         */

        int[] unsortedNums = {8,5,2,7,3};
        //int[] unsortedNums = {9,6,7,2,5,8};
        new SelectionSortMain().selectionSort(unsortedNums);
    }

    public void selectionSort(int[] arr) {
        System.out.println("--- SELECTION SORT ---");
        System.out.println("====> Original Array: " + displayNumArr(arr));

        if (arr.length>1) {
            int minIndex=0;
            for (int i=0; i<arr.length; i++) {
                minIndex=i;
                System.out.println("minIndex: " + minIndex + " and minIndex Value: " + arr[minIndex] + " -- processed array: " + displayNumArr(arr));
                int cnt=0;
                for (int j=i; j<arr.length; j++) {
                    System.out.println("** " + ++cnt + " comparing: " + arr[j] + " > " + arr[minIndex]);
                    if (arr[j] > arr[minIndex]) {
                        minIndex = j;
                    }
                    swap(arr, minIndex, j);
                }
            }
            System.out.println("====> Sorted Array: " + displayNumArr(arr));
        } else {
            System.out.println("Array length should be more than 1.");
        }
    }

    private String displayNumArr(int[] numArr) {
        String numArrStr="";
        for (int i=0; i<numArr.length; i++)
            numArrStr = numArrStr + numArr[i] + " ";
        return numArrStr;
    }

    private void swap(int arr[], int a, int b) {
        System.out.println("** swapping " + arr[a] + " with " + arr[b]);
        int tmp = arr[a];
        arr[a] = arr[b];
        arr[b] = tmp;
    }
}
