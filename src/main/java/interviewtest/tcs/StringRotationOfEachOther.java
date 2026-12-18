package interviewtest.tcs;

/**
 * Given two strings - check if these two strings are rotation of each other.
 *  String1 = ABCD
 *  String2 = CDAB.
 *  Find if CDAB is rotation of ABCD.
 */
public class StringRotationOfEachOther {

    public static void main(String[] args) {

        String str1 = "ABCD";
        //String str2 = "CDAB";
        String str2 = "CDAF";
        System.out.println(isStringRotationCheck(str1,str2));
    }

    private static boolean isStringRotationCheck(String s1, String s2) {

        System.out.println("s1: " + s1);
        System.out.println("s2: " + s2);
        System.out.println("s1+s1: " + (s1+s1));
        System.out.println("index of s2: " + (s1+s1).indexOf(s2));
        return (s1.length() == s2.length()) && ((s1 + s1).indexOf(s2) != -1);
    }
}
