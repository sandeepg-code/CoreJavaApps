package interviewprep.topics.stringclass;

import java.util.HashSet;
import java.util.Set;

/**
 * A Permutation is a re-arrangement of the elements of an ordered list of characters in such a way that each arrangement is unique with
 * respect to other arrangements. e.g. below are the permutations of string "ABC" - ABC, ACB, BAC, BCA, CBA, CAB.
 *
 * A String of length N has N! (N Factorial) permutations.
 */
public class S07_StringPermutation {

    public static void main(String[] args) {
        permutationOfString();
    }

    public static void permutationOfString() {
        System.out.println("********************** String Permutation **********************");
        String str = "ABC";
        Set<String> result = getPermutations(str);
        System.out.println("Permutation of " + str + " is " + result);
    }

    public static Set<String> getPermutations(String str) {
        // All permutations
        Set<String> permutationsSet = new HashSet<>();

        // invalid strings
        if (str == null || str.length() == 0) {
            permutationsSet.add("");
        } else {
            // First character in String
            char initial = str.charAt(0);

            // Full string without first character
            String rem = str.substring(1);

            // Recursive call
            Set<String> wordSet = getPermutations(rem);

            for(String word:wordSet) {
                for (int i=0; i<= word.length(); i++) {
                    permutationsSet.add(charInsertAt(word, initial, i));
                }
            }
        }
        return permutationsSet;
    }

    public static String charInsertAt(String str, char c, int position) {
        String begin = str.substring(0, position);
        String end = str.substring(position);
        return begin + c + end;
    }

}
