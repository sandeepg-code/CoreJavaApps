package interviewtest.archinsurance;

import java.util.HashMap;
import java.util.Map;

public class DuplicateSum {
    private int findSum(int[] num) {
        int sum = 0;
        Map<Integer, Integer> dataMap = new HashMap<>();
        for (int i=0; i<num.length; i++) {
            dataMap.put(num[i], dataMap.getOrDefault(num[i], 0)+1);
        }
        System.out.println(dataMap);
        for (Map.Entry<Integer, Integer> e : dataMap.entrySet()) {
            if (e.getValue() == 1) {
                sum += e.getKey();
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        DuplicateSum duplicateSum = new DuplicateSum();
        int[] data = {1,2,3,1,2,4,5};
        System.out.println("Sum: " + duplicateSum.findSum(data));
    }



}
