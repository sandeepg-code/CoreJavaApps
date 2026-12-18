package interviewprep.topics.stringclass;

import java.lang.reflect.Field;
import java.util.Arrays;

/**
 * String Memory Leak issue.
 *
 * The original value[] is unchanged. Thus, if you create a string with 10000 chars and create 100 substrings with 5-10 chars
 * in each, all 101 objects will have the same char array of size 10000 chars. It is memory wastage without any doubt.
 */
public class S05_StringMemoryLeakage {

    public static void main(String[] args) throws NoSuchFieldException, IllegalAccessException {
        memoryLeakIssue();
        fixedMemoryLeakIssue();
    }

    public static void memoryLeakIssue() throws NoSuchFieldException, IllegalAccessException {
        System.out.println("**************************** Memory Leak Issue ****************************");
        // Our main String
        String mainString = "i_love_java";
        // Substring holds value 'java'
        String subString = mainString.substring(7);

        System.out.println(mainString);
        System.out.println(subString);

        // Let's see what's inside mainString
        Field innerCharArray = String.class.getDeclaredField("value");
        innerCharArray.setAccessible(true);
        char[] chars = (char[]) innerCharArray.get(mainString);
        System.out.println(Arrays.toString(chars));

        // Now peek inside subString
        chars = (char[]) innerCharArray.get(subString);
        System.out.println(Arrays.toString(chars));
    }

    /**
     * Now substring has only characters which it needs, and intermediate string used to create our correct substring can be garbage collected
     * and thus leaving no memory footprint.
     */
    public static void fixedMemoryLeakIssue() throws NoSuchFieldException, IllegalAccessException {
        System.out.println("**************************** FIXED Memory Leak Issue ****************************");
        // Our main String
        String mainString = "i_love_java";
        // Substring holds value 'java'
        String subString = fancySubString(7, mainString);

        System.out.println(mainString);
        System.out.println(subString);

        // Let's see what's inside mainString
        Field innerCharArray = String.class.getDeclaredField("value");
        innerCharArray.setAccessible(true);
        char[] chars = (char[]) innerCharArray.get(mainString);
        System.out.println(Arrays.toString(chars));

        // Now peek inside subString
        chars = (char[]) innerCharArray.get(subString);
        System.out.println(Arrays.toString(chars));
    }

    // Our new method prevents memory leakage
    public static String fancySubString(int beginIndex, String original) {
        return new String(original.substring(beginIndex));
    }

}
