package interviewprep.topics.stringclass;

/**
 * String comparison with equals() and ==
 *
 * == operator compare for object references i.e. memory address equality.
 *
 * equals() method is overridden in String class, and it verifies the char sequences hold by string objects.
 */
public class S04_StringEqualsAndOperator {
    public static void main(String args[]) {
        System.out.println("********************** String comparison with equals() and == **********************");
        String s1 = "Cat";
        String s2 = "Cat";
        String s3 = new String("Cat");
        String s4 = new String("Cat");
        System.out.println("s1: " + s1);
        System.out.println("s2: " + s2);
        System.out.println("s3: " + s3);
        System.out.println("s4: " + s4);
        System.out.println("s1 == s2: " + (s1 == s2)); // true. Because both has same references to object
        System.out.println("s1 == s3: " + (s1 == s3)); // false. Both has different references to object.
        System.out.println("s4 == s3: " + (s4 == s3)); // false. Both has different references to object.
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // true. Both has same values, irrespective of its reference objects.
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // true. Both has same values, irrespective of its reference objects.
        System.out.println("s3.equals(s4): " + s3.equals(s4)); // true. Both has same values, irrespective of its reference objects.
    }
}
