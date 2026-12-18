package interviewprep.blindleetcode75qna.section2array;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class S3_ContainsDuplicate {

    public static void main(String[] args) {
        S3_ContainsDuplicate s3Obj = new S3_ContainsDuplicate();
        //int[] num = {3,4,5,1,5,7,9,8,3};
        int[] num = {1,2,3,4,5};
        s3Obj.mySolutionContainsDupes(num);
        System.out.println(s3Obj.blindSolutionContainsDupes(num));
    }

    private boolean mySolutionContainsDupes(int[] num) {
        boolean isDuplicate = false;
        Map<Integer, Integer> numAndCount = new HashMap<>();
        for (int i=0; i<num.length; i++) {
            if (numAndCount.containsKey(num[i])) {
                int cnt = numAndCount.get(num[i]) + 1;
                numAndCount.put(num[i], cnt);
                isDuplicate = true;
            } else {
                numAndCount.put(num[i], 1);
            }
        }
        System.out.println("Map: " + numAndCount);
        System.out.println("Contains Duplicate: " + isDuplicate);
        numAndCount.entrySet()
                .stream()
                .filter( m -> m.getValue() > 1)
                //.map(Map.Entry::getKey)
                .forEach(System.out::println);
        return isDuplicate;
    }

    private boolean blindSolutionContainsDupes(int[] num) {
        System.out.println("---------------------- Blind Solution ------------------------");
        Set<Integer> dupeSet = new HashSet<>();
        for (int i=0; i<num.length; i++) {
            if (dupeSet.contains(num[i])) {
                return true;
            } else {
                dupeSet.add(num[i]);
            }
        }
        return false;
    } // TC: O(n), SC: O(n)
}
