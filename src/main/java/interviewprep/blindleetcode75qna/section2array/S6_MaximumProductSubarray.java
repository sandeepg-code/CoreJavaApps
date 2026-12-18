package interviewprep.blindleetcode75qna.section2array;

import java.util.Arrays;

public class S6_MaximumProductSubarray {

    public static void main(String[] args) {
        S6_MaximumProductSubarray s6Obj = new S6_MaximumProductSubarray();
        //int[] num = {-2,1,-3,4,-1,2,1,-5,4};
        //int[] num = {2,3,-2,4};
        int[] num = {2,3};

        s6Obj.maxProduct(num);
    }

    private int maxProduct(int[] num) {
        int ans = num[0];
        int min=1, max=1;
        System.out.println("Maximum Product Subarray: "+ Arrays.toString(num));
        for (int i=0; i<num.length; i++) {
            if (num[i]==0) {
                min=1;
                max=1;
                ans = Math.max(ans, num[i]);
                continue;
            }
            int tmp = min;
            min = Math.min(num[i], Math.min(num[i]*min, num[i]*max));
            max = Math.max(num[i], Math.max(num[i]*tmp, num[i]*max));
            ans = Math.max(ans,max);
        }
        System.out.println("Result: " + ans);
        return ans;
    } // TC: O(n), SC: O(1)
}
