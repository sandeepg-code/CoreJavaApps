package algorithms.sorting.insertion;

/**
* Source: https://www.scaler.com/topics/data-structures/stable-sorting-algorithm/
* */
public class InsertionSortMain {

    public static void main(String[] args) {
        //int[] unsortedNums = {8,5,2,7,3};
        int[] unsortedNums = {9,6,7,2,5,8};
        new InsertionSortMain().insertionSort(unsortedNums);
    }

    public void insertionSort(int[] numArr) {
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("=====> Original Number array: " + displayNumArr(numArr) + " amd array length: " + numArr.length);
        //System.out.println("--------------------------------------------------------------------------");
        if (numArr.length>1) {
            int key;
            int i;
            for (int j = 1; j<numArr.length; j++) {
                key = numArr[j];
                System.out.print("\t\t\t key: " + key + "\t");
                i = j-1;
                while (i>=0 && numArr[i] > key) {
                    numArr[i+1] = numArr[i];
                    i = i-1;
                }
                numArr[i+1] = key;
                //if (i>=0)
                    //System.out.print(numArr[i] + " " + numArr[i+1] + " " + numArr[j] + " --> ");

                System.out.print(" --> \t" + displayNumArr(numArr)+"\n");
            }
            //System.out.println("--------------------------------------------------------------------------");
            System.out.println("=====> Sorted Number array: " + displayNumArr(numArr) + " amd array length: " + numArr.length);
            System.out.println("--------------------------------------------------------------------------");
        } else {
            System.out.println("At least 2 numbers are required for Insertion Sort.");
        }
    }

    private String displayNumArr(int[] numArr) {
        String numArrStr="";
        for (int i=0; i<numArr.length; i++)
            numArrStr = numArrStr + numArr[i] + " ";
        return numArrStr;
    }
}
