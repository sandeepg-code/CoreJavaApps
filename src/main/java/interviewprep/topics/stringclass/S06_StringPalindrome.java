package interviewprep.topics.stringclass;

/**
 * A String is said to be Palindrome if it's value is same when reversed. To check Palindrome, simply reverse
 * the String and check the content of original string and reversed String.
 */
public class S06_StringPalindrome {

    public static void main(String[] args) {
        palindromeUsingStringBuilder();
    }

    private static void palindromeUsingStringBuilder() {
        System.out.println("************************** PALINDROME USING STRINGBUILDER **************************");
        String originalString = "abcdcba";
        System.out.println("Original: " + originalString);
        StringBuilder stringBuilder = new StringBuilder(originalString);
        String reverseString = stringBuilder.reverse().toString();
        System.out.println("Reverse: " + reverseString);

        boolean isPalindrome = originalString.equals(reverseString);
        System.out.println("Is Palindrome? " + isPalindrome);
    }

    private static void palindromeUsingCustomLogic() {
        // To-Do
    }
}
