package interviewprep.topics.stringclass;

/**
 * String pool is a special memory area separate from regular heap memory where these string constants are stored.
 * These objects are referred string variables during the life cycle of the application.
 */
public class S02_StringPool {
    public static void main(String args[]) {
        System.out.println("************************ String Pool ************************");
        String str1 = "Cat";
        String str2 = "Cat";
        String str3 = new String("Cat");
        System.out.println("str1: " + str1);
        System.out.println("str2: " + str2);
        System.out.println("str3: " + str3);
        System.out.println("str1 == str2: " + (str1 == str2));
        System.out.println("str1 == str3: " + (str1 == str3));
        System.out.println("str2 == str3: " + (str2 == str3));
    }
}
