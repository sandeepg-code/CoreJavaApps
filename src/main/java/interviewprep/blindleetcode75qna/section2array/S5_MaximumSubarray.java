package interviewprep.blindleetcode75qna.section2array;

import java.util.Arrays;

public class S5_MaximumSubarray {

    public static void main(String[] args) {
        S5_MaximumSubarray s5Obj = new S5_MaximumSubarray();
        int[] num = {-2,1,-3,4,-1,2,1,-5,4};
        s5Obj.maxSubArry(num);
    }

    // Blind Solution
    private int maxSubArry(int[] num) {
        int curr = num[0];
        int max = num[0];
        System.out.println(Arrays.toString(num));
        for (int i=0; i<num.length; i++) {
            curr = Math.max(num[i], num[i]+curr);
            max = Math.max(max, curr);
        }
        System.out.println("Maximum sub array Sum: " + max);
        return max;

    } // TC: O(n), SC: O(1)
}
