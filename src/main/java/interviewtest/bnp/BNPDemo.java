package interviewtest.bnp;

import java.util.ArrayList;
import java.util.List;

public class BNPDemo {

    public static void main(String[] args) {

        System.out.println(displayOddNumbers(2,5));
    }

    public static String findIntegers (int[] arr, int k) {

        return "";
    }

    /**
     * 2. Odd Numbers!
     *      Given two integers l and r, print all the odd numbers between l and r (l and r inclusive).
     * @param l
     * @param r
     * @return
     */
    public static List<Integer> displayOddNumbers(int l, int r) {
        List<Integer> oddInts = new ArrayList<Integer>();
        for (int i=l; i<=r; i++) {
            if (i%2!=0) {
                System.out.println(i);
                oddInts.add(i);
            }
        }
        return oddInts;
    }

    /**
     * 3. Which of the following sorting algorithms has the best asymptotic runtime complexity?
     *  [ Bubble / Heap / Selection / Insertion ]
     */


}


