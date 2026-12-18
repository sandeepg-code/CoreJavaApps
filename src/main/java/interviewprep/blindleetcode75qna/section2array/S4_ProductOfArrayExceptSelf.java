package interviewprep.blindleetcode75qna.section2array;

import java.util.Arrays;

/**
 * Product of Array Except Self
 *
 * Given an integer array "num" return an array "answer" such that "answer[i]" is equal to the product of all
 * the elements of "num" except "num[i]"
 * The product of any prefix or suffix of "num" is guaranteed to fit in a 32-bit integer.
 * You must write an algorithm that runs in O(n) time and without using the division operation.
 *
 * E.g.
 * Input: num = [1,2,3,4]
 * Output: [24,12,8,6]
 */
public class S4_ProductOfArrayExceptSelf {

    public static void main(String[] args) {
        S4_ProductOfArrayExceptSelf s4Obj = new S4_ProductOfArrayExceptSelf();
        int[] num = {1,2,3,4};
        //int[] num = {5,6,7,8};
       // int[] num = {-1,1,0,-3,3};

        int[] result = null;
        result = s4Obj.mySolution(num);
        //Arrays.stream(result).forEach(System.out::print);
        //System.out.println("Solution Result: " + Arrays.toString(result));

        result = s4Obj.productExceptSelf(num);
        //Arrays.stream(result).forEach(System.out::print);
        System.out.println("Blind Solution Result: " + Arrays.toString(result));

        result = s4Obj.mySolution2(num);
        //System.out.println("Solution2 Result: " + Arrays.toString(result));
    }

    private int[] mySolution(int[] num) {
        int arrLen = num.length;
        int[] answer = new int[arrLen];
        System.out.println("Given Array: " + Arrays.toString(num));
        //Arrays.stream(num).forEach(System.out::print);
        //System.out.println();

        for (int i=0; i<arrLen; i++) {
            //System.out.print(i + " :: " + num[i] + " || ");
            int result = 1;
            for (int j=0; j<arrLen; j++) {
                if (i!=j) {
                    //System.out.print(/*i + " :: " + j + " ====> " +*/ result + " * " + num[j] + " = " + (result*num[j]) + ", ");
                    result = result * num[j];
                }
            }
            //System.out.println("\n------------------------------------------------------------------------------------------------------------");
            answer[i] = result;
        }

        return answer;
    }

    private int[] mySolution2(int[] num) {
        //System.out.println("In solution2.." + Arrays.toString(num));
        int skipElement=0;
        int[] result = new int[num.length];

        while (skipElement < num.length) {
            int product = 1;
            for (int i=0; i<num.length; i++) {
                if (skipElement != i) {
                    product = product * num[i];
                }
            }
            result[skipElement] = product;
            skipElement++;
        }
        return result;
    }

    // Blind Solution
    private int[] productExceptSelf(int[] num) {
        int[] prefixProduct = new int[num.length];
        prefixProduct[0] = 1;
        for (int i=1; i<num.length; i++) {
            //System.out.println(i + " :: " + prefixProduct[i] + " * " + num[i-1] + " = " + (prefixProduct[i-1] * num[i-1]));
            prefixProduct[i] = prefixProduct[i-1] * num[i-1];
        }
        //System.out.println("-----------------");
        //System.out.println("PrefixProduct: " + Arrays.toString(prefixProduct));
        int suffixProduct = 1;
        for (int i=num.length-1; i>=0; i--) {
            System.out.println(i + " :: " + prefixProduct[i] + " * " + suffixProduct + " = " + (prefixProduct[i] * suffixProduct) + " && " + suffixProduct + " * " + num[i] + " = " + (suffixProduct * num[i]));
            prefixProduct[i] = prefixProduct[i] * suffixProduct;
            suffixProduct = suffixProduct * num[i];
        }

        return prefixProduct;
    }
}
