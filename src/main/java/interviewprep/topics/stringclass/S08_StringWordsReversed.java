package interviewprep.topics.stringclass;

/**
 * To reverse each word separately, first, tokenize the string and get all words separate in an array. Then
 * apply reverse word logic to each word, and finally concatenate all words.
 */
public class S08_StringWordsReversed {

    public static void main(String[] args) {
        reversString();
    }

    public static void reversString() {
        System.out.println("*********************** Reverse all String words ***********************");

        String blogName = "how to do in java dot com";
        System.out.println(blogName);

        // split on white space
        String[] tokens = blogName.split(" ");

        // It will store reversed words
        StringBuffer finalString = new StringBuffer();

        // Loop all words and reverse them
        for (String token : tokens) {
            String reversed = new StringBuffer(token).reverse().toString();
            finalString.append(reversed);
            finalString.append(" ");
        }

        // Check final String
        System.out.println(finalString.toString());
    }
}
