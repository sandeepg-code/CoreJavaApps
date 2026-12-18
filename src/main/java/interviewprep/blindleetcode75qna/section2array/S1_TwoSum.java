package interviewprep.blindleetcode75qna.section2array;


import java.util.HashMap;
import java.util.Map;

public class S1_TwoSum {

    public static void main(String[] args) {
        int[] nums = {2,7,11,15};
        int target = 9;
        S1_TwoSum s1Obj = new S1_TwoSum();
        s1Obj.mySolutionForTwoSum(nums, target);
        s1Obj.blindSolution(nums,target);
    }

    private void mySolutionForTwoSum(int[] nums, int target) {

        for (int i=0; i<nums.length-1; i++) {
            if (nums[i] + nums[i+1] == target) {
                System.out.println(nums[i] + " + " + nums[i+1] + " = " + target );
            }
        }
    } // TC: O(n)^2, SC: O(1)

    private int[] blindSolution(int[] nums, int target) {
        int[] ans = new int[2];
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            int diff = target - nums[i];    // (nums[i],diff)
            if ( !map.containsKey(diff) ) {
                map.put(nums[i],i);
            } else {
                ans[0] = i;
                ans[1] = map.get(diff);
            }
        }
        System.out.println(nums[ans[0]] + " + " + nums[ans[1]] + " = " + target);
        return ans;
    }
}
