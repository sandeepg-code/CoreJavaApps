package interviewprep.hackerearth.basic;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Problem
 * You have been given a String S. You need to find and print whether this string is a palindrome or not. If yes, print "YES" (without quotes), else print "NO" (without quotes).
 *
 * Input Format
 * The first and only line of input contains the String S. The String shall consist of lowercase English alphabets only.
 *
 * Output Format
 * Print the required answer on a single line.
 *
 * Constraints: 1 <= |S| <= 100
 *
 * Note: String S consists of lowercase English Alphabets only.
 *
 * Sample Input: aba | izvnxvusaemgsgujwjaxkwdyeufbpfgbilfyxozyssuufxwfduudfwxfuussyzoxyflibgfpbfueydwkxajwjugsgmeasuvxnvzi | moon
 * Sample Output: YES | YES | NO
 */
public class PalindromicString {

    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String name = null; //br.readLine();                // Reading input from STDIN
        //System.out.println(name);
        name = "hello"; //"madam";
        System.out.println(new PalindromicString().checkPalindromeString(name));
        System.out.println(new PalindromicString().isPalindrome(name));
    }

    public String checkPalindromeString(String name) {
        //System.out.println(name);
        String reversed = null;
        StringBuilder sb = new StringBuilder(name);
        sb = sb.reverse();
        reversed = sb.toString();
        //System.out.println(reversed);
        if (name.equalsIgnoreCase(reversed))
            return "YES";
        else
            return "NO";
    }

    public boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length()-1;
        System.out.println("isPalindrome checking for string " + str + " its length is " + str.length() + " and length-1 is " + (str.length()-1));

        while (left < right) {
            if (str.charAt(left) != str.charAt(right))
                return false;
            System.out.println("left: " + left + ", right: " + right);
            left++;
            right--;
        }
        return true;
    }

}
