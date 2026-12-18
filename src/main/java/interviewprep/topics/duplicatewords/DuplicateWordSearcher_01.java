package interviewprep.topics.duplicatewords;

import java.util.*;

/**
 * Source: https://howtodoinjava.com/java/string/how-to-find-duplicate-words-in-a-string-in-java/
 *
 * This can be solved using some overly-complex algorithms also, but in this post, I will propose rather an easy way using
 * Java Collections API.
 */
public class DuplicateWordSearcher_01 {

    public static void main(String[] args) {
        System.out.println("*************************** Duplicate Word Search ***************************");
        String text = "a r b k c d se f g a d f s s f d s ft gh f ws w f v x s g h d h j j k f sd j e wed a d f";
        List<String> list = Arrays.asList(text.split(" "));
        System.out.println("Word List: " + list + " and Word Count: " + list.size());
        Set<String> uniqueWords = new HashSet<String>(list);
        for (String word:uniqueWords) {
            System.out.print(word + ": " + Collections.frequency(list, word) + "\t");
        }
        System.out.println("\nUnique Word: " + uniqueWords + " and Unique Word Count: " + uniqueWords.size());
    }
}
